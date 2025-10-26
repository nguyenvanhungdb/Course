package Project.com.example.onlineCourse.domain.service.user;

import Project.com.example.onlineCourse.application.dto.request.user.AccountStatusRequest;
import Project.com.example.onlineCourse.application.dto.request.user.UserRequest;
import Project.com.example.onlineCourse.application.dto.request.user.UserRoleRequest;
import Project.com.example.onlineCourse.application.dto.response.UserResponse;
import Project.com.example.onlineCourse.domain.entity.Role;
import Project.com.example.onlineCourse.domain.entity.User;
import Project.com.example.onlineCourse.domain.entity.UserRole;
import Project.com.example.onlineCourse.domain.enums.AccountStatus;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.RoleRepository;
import Project.com.example.onlineCourse.domain.repository.UserRepository;
import Project.com.example.onlineCourse.domain.repository.UserRoleRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.user.UserMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService implements IUserService {
  private final UserRepository userRepository;
  private final UserMapper userMapper;
  private final RoleRepository roleRepository;
  private final PasswordEncoder passwordEncoder;
  private final UserRoleRepository userRoleRepository;

  @Override
  public UserResponse createUser(UserRequest request) {
    User newUser = userMapper.toUser(request);
    if (userRepository.existsByEmail(newUser.getEmail())) {
      throw new IllegalArgumentException("Email already exists: " + newUser.getEmail());
    }
    newUser.setPassword(passwordEncoder.encode(newUser.getPassword()));
    newUser.setStatus(AccountStatus.ACTIVE);
    Role memberRole = roleRepository.findByName("ROLE_MEMBER")
            .orElseThrow(() -> new RuntimeException("Role not found"));
    UserRole userRole = new UserRole();
    userRole.setUser(newUser);
    userRole.setRole(memberRole);
    newUser.setRole(List.of(userRole));
    userRepository.save(newUser);
    return userMapper.toUserResponse(newUser);
  }


  @Override
  public UserResponse getUserById(Long id) {
    User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found with id: " + id));
    return userMapper.toUserResponse(user);
  }

  @Override
  public UserResponse updateTotalUser(Long id, UserRequest request) {
    User user = userRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("User not found with id: " + id));
    userMapper.updateUserFromRequest(request, user);
    return userMapper.toUserResponse(userRepository.save(user));
  }

  @Override
  public UserResponse updateRoles(Long id, UserRoleRequest request) {
    User user = userRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("User not found with id: " + id));
    Role currentRole = roleRepository.findById(request.getRoleId())
            .orElseThrow(() -> new NotFoundException("Role not found with name: " + request.getRoleId()));
    UserRole userRole = new UserRole();
    userRole.setUser(user);
    userRole.setRole(currentRole);
    userRepository.save(user);
    userRoleRepository.save(userRole);
    return userMapper.toUserResponse(user);
  }

  @Override
  public UserResponse getUserByEmail(String email) {
    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new NotFoundException("User not found with email: " + email));
    return userMapper.toUserResponse(user);
  }

  @Override
  public UserResponse updatePassword(Long id, String newPassword) {
    User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found with id: " + id));
    user.setPassword(passwordEncoder.encode(newPassword));
    userRepository.save(user);
    return userMapper.toUserResponse(user);
  }

  @Override
  public UserResponse updateAccountStatus(Long id, AccountStatusRequest request) {
    User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found with id: " + id));
    user.setStatus(request.getStatus());
    user.setBannedReason(request.getBannedReason());
    user.setBannedAt(LocalDateTime.now());
    userRepository.save(user);
    return userMapper.toUserResponse(user);
  }

  @Override
  public UserResponse updateProfileImage(Long id, String profileImage) {
    return null;
  }

  @Override
  public UserResponse updateThumbnailImage(Long id, String thumbnailImage) {
    return null;
  }

//  @Override
//  public UserResponse updateProfileImage(Long id, Blob profileImage) {
//    User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found with id: " + id));
//    user.setProfileImage(profileImage);
//    userRepository.save(user);
//    return userMapper.toUserResponse(user);
//  }

//  @Override
//  public UserResponse updateThumbnailImage(Long id, Blob thumbnailImage) {
//    User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found with id: " + id));
//    user.setThumbnailImage(thumbnailImage);
//    userRepository.save(user);
//    return userMapper.toUserResponse(user);
//  }
}

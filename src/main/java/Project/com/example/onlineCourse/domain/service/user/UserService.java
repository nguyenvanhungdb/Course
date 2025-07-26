package Project.com.example.onlineCourse.domain.service.user;

import Project.com.example.onlineCourse.application.dto.request.user.UserRequest;
import Project.com.example.onlineCourse.application.dto.response.UserResponse;
import Project.com.example.onlineCourse.domain.entity.User;
import Project.com.example.onlineCourse.domain.enums.AccountStatus;
import Project.com.example.onlineCourse.domain.enums.RoleStatus;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.UserRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.user.UserMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.sql.Blob;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService implements IUserService {
  private final UserRepository userRepository;
  private final UserMapper userMapper;

  @Override
  public UserResponse createUser(UserRequest userRequest) {
    User newUser = userMapper.toUser(userRequest);
    List<RoleStatus> defaultRoles = new ArrayList<RoleStatus>();
    defaultRoles.add(RoleStatus.USER);
    newUser.setRoles(defaultRoles);
    newUser.setStatus(AccountStatus.ACTIVE);
    userRepository.save(newUser);
    return userMapper.toUserResponse(newUser);
  }

  @Override
  public UserResponse getUserById(Long id) {
    User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found with id: " + id));
    return userMapper.toUserResponse(user);
  }

  @Override
  public UserResponse updateTotalUser(Long id, User userUpdate) {
    User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found with id: " + id));
    user.setName(userUpdate.getName());
    user.setEmail(userUpdate.getEmail());
    user.setRoles(userUpdate.getRoles());
    user.setBirthDate(userUpdate.getBirthDate());
    user.setAddress(userUpdate.getAddress());
    user.setPhoneNumber(userUpdate.getPhoneNumber());
    user.setGender(userUpdate.getGender());
    user.setIntroduce(userUpdate.getIntroduce());
//    user.setProfileImage(userUpdate.getProfileImage());
//    user.setThumbnailImage(userUpdate.getThumbnailImage());
    user.setStatus(userUpdate.getStatus());
    user.setBannedReason(userUpdate.getBannedReason());
    user.setBannedAt(userUpdate.getBannedAt());
    userRepository.save(user);
    return userMapper.toUserResponse(user);
  }

  @Override
  public UserResponse updateDetails(Long id, UserRequest request) {
    User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found with id: " + id));
    user.setName(request.getName());
    user.setEmail(request.getEmail());
    user.setPassword(request.getPassword());
    user.setBirthDate(request.getBirthDate());
    user.setAddress(request.getAddress());
    user.setPhoneNumber(request.getPhoneNumber());
    userRepository.save(user);
    return userMapper.toUserResponse(user);
  }

  @Override
  public UserResponse updateRoles(Long id, List<RoleStatus> roles) {
    User user = userRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("User not found with id: " + id));
    user.setRoles(roles);
    userRepository.save(user);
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
    user.setPassword(newPassword);
    userRepository.save(user);
    return userMapper.toUserResponse(user);
  }

  @Override
  public UserResponse updateAccountStatus(Long id, AccountStatus status, String bannedReason, LocalDateTime bannedAt) {
    User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found with id: " + id));
    user.setStatus(status);
    user.setBannedReason(bannedReason);
    user.setBannedAt(LocalDateTime.now());
    userRepository.save(user);
    return userMapper.toUserResponse(user);
  }

  @Override
  public UserResponse updateProfileImage(Long id, Blob profileImage) {
    User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found with id: " + id));
    user.setProfileImage(profileImage);
    userRepository.save(user);
    return userMapper.toUserResponse(user);
  }

  @Override
  public UserResponse updateThumbnailImage(Long id, Blob thumbnailImage) {
    User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found with id: " + id));
    user.setThumbnailImage(thumbnailImage);
    userRepository.save(user);
    return userMapper.toUserResponse(user);
  }
}

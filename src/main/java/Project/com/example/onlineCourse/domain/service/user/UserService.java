package Project.com.example.onlineCourse.domain.service.user;

import Project.com.example.onlineCourse.application.dto.request.user.UserRequest;
import Project.com.example.onlineCourse.domain.entity.User;
import Project.com.example.onlineCourse.domain.enums.AccountStatus;
import Project.com.example.onlineCourse.domain.enums.RoleStatus;
import Project.com.example.onlineCourse.domain.exception.GloballyExceptionHandler;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.UserRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.sql.Blob;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final GloballyExceptionHandler globallyExceptionHandler;

    @Override
    public User createUser(UserRequest userRequest) {
        User newUser = userMapper.toUser(userRequest);
        return userRepository.save(newUser);
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with id: " + id));
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.findById(id).ifPresentOrElse(userRepository::delete, () -> {
            throw new NotFoundException("User not found with id: " + id);
        });
    }

    @Override
    public User updateTotalUser(Long id, User userUpdate) {
        User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found with id: " + id));
        user.setName(userUpdate.getName());
        user.setEmail(userUpdate.getEmail());
        user.setRole(userUpdate.getRole());
        user.setBirthDate(userUpdate.getBirthDate());
        user.setAddress(userUpdate.getAddress());
        user.setPhoneNumber(userUpdate.getPhoneNumber());
        user.setGender(userUpdate.getGender());
        user.setIntroduce(userUpdate.getIntroduce());
        user.setProfileImage(userUpdate.getProfileImage());
        user.setThumbnailImage(userUpdate.getThumbnailImage());
        user.setStatus(userUpdate.getStatus());
        user.setBannedReason(userUpdate.getBannedReason());
        user.setBannedAt(userUpdate.getBannedAt());
        return userRepository.save(user);
    }

    @Override
    public User updateDetails(Long id, UserRequest request) {
        User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found with id: " + id));
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setRole(request.getRoles());
        user.setBirthDate(request.getBirthDate());
        user.setAddress(request.getAddress());
        user.setPhoneNumber(request.getPhoneNumber());
        return userRepository.save(user);
    }

    @Override
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("User not found with email: " + email));
    }

    @Override
    public User addRole(Long id, List<RoleStatus> roles) {
        User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found with id: " + id));
        List<RoleStatus> currentRoles = user.getRole();
        for (RoleStatus role : roles) {
            if (!currentRoles.contains(role)) {
                currentRoles.add(role);
            }
        }
        user.setRole(currentRoles);
        return userRepository.save(user);
    }

    @Override
    public User removeRole(Long id, List<RoleStatus> role) {
        User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found with id: " + id));
        List<RoleStatus> currentRoles = user.getRole();
        if (!currentRoles.isEmpty()) {
            currentRoles.removeAll(role);
            user.setRole(currentRoles);
            return userRepository.save(user);
        }
        return user;
    }


    @Override
    public User updatePassword(Long id, String password) {
        User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found with id: " + id));
        user.setPassword(password);
        return userRepository.save(user);
    }

    @Override
    public User updateAccountStatus(Long id, AccountStatus status, String bannedReason, LocalDateTime bannedAt) {
        User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found with id: " + id));
        user.setStatus(status);
        user.setBannedReason(bannedReason);
        user.setBannedAt(LocalDateTime.now());
        return userRepository.save(user);
    }

    @Override
    public User updateProfileImage(Long id, Blob profileImage) {
        User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found with id: " + id));
        user.setProfileImage(profileImage);
        return userRepository.save(user);
    }

    @Override
    public User updateThumbnailImage(Long id, Blob thumbnailImage) {
        User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found with id: " + id));
        user.setThumbnailImage(thumbnailImage);
        return userRepository.save(user);
    }
}

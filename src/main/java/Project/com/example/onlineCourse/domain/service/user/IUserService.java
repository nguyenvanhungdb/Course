package Project.com.example.onlineCourse.domain.service.user;

import Project.com.example.onlineCourse.application.dto.request.user.UserRequest;
import Project.com.example.onlineCourse.application.dto.response.UserResponse;
import Project.com.example.onlineCourse.domain.entity.User;
import Project.com.example.onlineCourse.domain.enums.AccountStatus;
import Project.com.example.onlineCourse.domain.enums.RoleStatus;

import java.sql.Blob;
import java.time.LocalDateTime;
import java.util.List;

public interface IUserService {
  UserResponse createUser(UserRequest userRequest);

  UserResponse getUserById(Long id);

  UserResponse updateTotalUser(Long id, User user);

  UserResponse updateDetails(Long id, UserRequest request);

  UserResponse updateRoles(Long id, List<RoleStatus> roles);

  UserResponse getUserByEmail(String email);

  UserResponse updatePassword(Long id, String password);

  UserResponse updateAccountStatus(Long id, AccountStatus status, String bannedReason, LocalDateTime bannedAt);

  UserResponse updateProfileImage(Long id, String profileImage);

  UserResponse updateThumbnailImage(Long id, String thumbnailImage);

}

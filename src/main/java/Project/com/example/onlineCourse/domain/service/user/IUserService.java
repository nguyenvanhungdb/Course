package Project.com.example.onlineCourse.domain.service.user;

import Project.com.example.onlineCourse.application.dto.request.user.UserRequest;
import Project.com.example.onlineCourse.domain.entity.User;
import Project.com.example.onlineCourse.domain.enums.AccountStatus;
import Project.com.example.onlineCourse.domain.enums.RoleStatus;

import java.sql.Blob;
import java.time.LocalDateTime;
import java.util.List;

public interface IUserService {
  User createUser(UserRequest userRequest);

  User getUserById(Long id);

  void deleteUser(Long id);

  User updateTotalUser(Long id, User user);

  User updateDetails(Long id, UserRequest request);

  User updateRoles(Long id, List<RoleStatus> roles);

  User getUserByEmail(String email);

  User addRole(Long id, List<RoleStatus> role);

  User removeRole(Long id, List<RoleStatus> role);

  User updatePassword(Long id, String password);

  User updateAccountStatus(Long id, AccountStatus status, String bannedReason, LocalDateTime bannedAt);

  User updateProfileImage(Long id, Blob profileImage);

  User updateThumbnailImage(Long id, Blob thumbnailImage);

}

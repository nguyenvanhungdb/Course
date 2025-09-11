package Project.com.example.onlineCourse.domain.service.user;

import Project.com.example.onlineCourse.application.dto.request.user.AccountStatusRequest;
import Project.com.example.onlineCourse.application.dto.request.user.UserRequest;
import Project.com.example.onlineCourse.application.dto.request.user.UserRoleRequest;
import Project.com.example.onlineCourse.application.dto.response.UserResponse;

import java.sql.Blob;

public interface IUserService {
  UserResponse createUser(UserRequest userRequest);

  UserResponse getUserById(Long id);

  UserResponse updateTotalUser(Long id, UserRequest request);

  UserResponse updateRoles(Long id, UserRoleRequest request);

  UserResponse getUserByEmail(String email);

  UserResponse updatePassword(Long id, String password);

  UserResponse updateAccountStatus(Long id, AccountStatusRequest request);

  UserResponse updateProfileImage(Long id, String profileImage);

  UserResponse updateThumbnailImage(Long id, String thumbnailImage);

}

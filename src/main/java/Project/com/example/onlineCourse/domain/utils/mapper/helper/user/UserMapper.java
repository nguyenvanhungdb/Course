package Project.com.example.onlineCourse.domain.utils.mapper.helper.user;

import Project.com.example.onlineCourse.application.dto.request.user.AccountStatusRequest;
import Project.com.example.onlineCourse.application.dto.request.user.PasswordRequest;
import Project.com.example.onlineCourse.application.dto.request.user.UserRequest;
import Project.com.example.onlineCourse.application.dto.response.UserResponse;
import Project.com.example.onlineCourse.domain.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = {UserMapperHelper.class})
public interface UserMapper {
  User toUser(UserRequest request);

  User changePassword(PasswordRequest request);

  User banUser(AccountStatusRequest request);

  UserResponse toUserResponse(User user);

  void updateUserFromRequest(UserRequest request, @MappingTarget User user);
}

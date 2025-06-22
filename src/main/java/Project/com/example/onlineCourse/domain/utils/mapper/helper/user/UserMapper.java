package Project.com.example.onlineCourse.domain.utils.mapper.helper.user;

import Project.com.example.onlineCourse.application.dto.request.user.UserRequest;
import Project.com.example.onlineCourse.application.dto.response.UserResponse;
import Project.com.example.onlineCourse.domain.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {UserMapperHelper.class})
public interface UserMapper {
  User toUser(UserRequest userRequest);

  UserResponse toUserResponse(User user);
}

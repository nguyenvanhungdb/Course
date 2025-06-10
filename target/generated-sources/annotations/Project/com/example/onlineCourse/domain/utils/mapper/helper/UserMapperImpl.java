package Project.com.example.onlineCourse.domain.utils.mapper.helper;

import Project.com.example.onlineCourse.application.dto.request.user.UserRequest;
import Project.com.example.onlineCourse.application.dto.response.UserResponse;
import Project.com.example.onlineCourse.domain.entity.User;
import Project.com.example.onlineCourse.domain.enums.RoleStatus;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-06-10T22:24:56+0700",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 23.0.2 (Homebrew)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public User toUser(UserRequest userRequest) {
        if ( userRequest == null ) {
            return null;
        }

        User user = new User();

        user.setName( userRequest.getName() );
        user.setEmail( userRequest.getEmail() );
        List<RoleStatus> list = userRequest.getRoles();
        if ( list != null ) {
            user.setRoles( new ArrayList<RoleStatus>( list ) );
        }
        user.setBirthDate( userRequest.getBirthDate() );
        user.setAddress( userRequest.getAddress() );
        user.setPhoneNumber( userRequest.getPhoneNumber() );

        return user;
    }

    @Override
    public UserResponse toUserResponse(User user) {
        if ( user == null ) {
            return null;
        }

        UserResponse userResponse = new UserResponse();

        return userResponse;
    }
}

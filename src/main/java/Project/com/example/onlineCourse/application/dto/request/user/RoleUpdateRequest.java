package Project.com.example.onlineCourse.application.dto.request.user;

import Project.com.example.onlineCourse.domain.enums.RoleStatus;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RoleUpdateRequest {
  private List<RoleStatus> roles;
}

package Project.com.example.onlineCourse.application.dto.request.role;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RoleRequest {
  @NonNull
  String name;

  @NonNull
  String description;

}

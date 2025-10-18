package Project.com.example.onlineCourse.application.dto.request.user_certificate;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class UserCertiRequest {
  @NotNull
  Long certificateId;

  @NotNull
  Long userId;
}

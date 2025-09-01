package Project.com.example.onlineCourse.application.dto.request.user;

import Project.com.example.onlineCourse.domain.enums.AccountStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AccountStatusRequest {

  AccountStatus status;
  LocalDateTime bannedAt;

  @NotNull
  @NotBlank
  @Size(min = 1, max = 255, message = "Question must be between 1 and 255 characters")
  String bannedReason;
}

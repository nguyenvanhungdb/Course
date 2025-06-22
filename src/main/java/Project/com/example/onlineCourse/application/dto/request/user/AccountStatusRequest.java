package Project.com.example.onlineCourse.application.dto.request.user;

import Project.com.example.onlineCourse.domain.enums.AccountStatus;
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
  String bannedReason;
}

package Project.com.example.onlineCourse.application.dto.response;

import Project.com.example.onlineCourse.domain.enums.AccountStatus;
import Project.com.example.onlineCourse.domain.enums.GenderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class UserResponse {
  Long id;
  String name;
  String email;
  LocalDate birthDate;
  GenderStatus gender;
  String introduce;
  String job;
  AccountStatus status;
}

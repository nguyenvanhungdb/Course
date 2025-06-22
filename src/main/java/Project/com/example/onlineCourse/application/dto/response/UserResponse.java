package Project.com.example.onlineCourse.application.dto.response;

import Project.com.example.onlineCourse.domain.enums.AccountStatus;
import Project.com.example.onlineCourse.domain.enums.GenderStatus;
import Project.com.example.onlineCourse.domain.enums.RoleStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class UserResponse {
  Long id;
  String name;
  String email;
  List<RoleStatus> roles;
  LocalDate birthDate;
  GenderStatus gender;
  String introduce;
  String job;
  Long totalFollowers;
  AccountStatus status;
}

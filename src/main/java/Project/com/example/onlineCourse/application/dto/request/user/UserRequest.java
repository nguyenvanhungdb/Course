package Project.com.example.onlineCourse.application.dto.request.user;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserRequest {
  String name;
  String email;
  String password;
  //  List<RoleStatus> roles;
  LocalDate birthDate;
  String address;
  String phoneNumber;
}

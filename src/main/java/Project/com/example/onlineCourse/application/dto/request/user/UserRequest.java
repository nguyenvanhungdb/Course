package Project.com.example.onlineCourse.application.dto.request.user;

import Project.com.example.onlineCourse.domain.enums.GenderStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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

  @NotBlank
  @NotNull
  @Size(min = 1, max = 255, message = "Name must be between 1 and 255 characters")
  String name;

  @NotBlank
  @NotNull
  @Size(min = 1, max = 50, message = "Email must be between 1 and 50 characters")
  String email;

  @NotBlank
  @NotNull
  @Size(min = 1, max = 50, message = "Password must be between 1 and 50 characters")
  String password;

  LocalDate birthDate;


  String address;

  @Size(min = 1, max = 10, message = "Password must be between 1 and 10 characters")
  String phoneNumber;
  GenderStatus gender;
  String introduce;
  String job;
}

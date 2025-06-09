package Project.com.example.onlineCourse.application.dto.response.course;

import Project.com.example.onlineCourse.domain.enums.GenderStatus;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class UserResponse {
    String name;
    String email;
    LocalDate birthDate;
    GenderStatus gender;
    String introduce;
    String job;
    Long totalFollowers;
}

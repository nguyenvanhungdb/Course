package Project.com.example.onlineCourse.application.dto.request.user;

import Project.com.example.onlineCourse.domain.enums.RoleStatus;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserRequest {
    String name;
    String email;
    String password;
    List<RoleStatus> roles; // Assuming roles are passed as a comma-separated string
    LocalDate birthDate; // Format: YYYY-MM-DD
    String address;
    String phoneNumber;
}

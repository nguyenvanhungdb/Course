package Project.com.example.onlineCourse.application.dto.request.course;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserRequest {
    String name;
    String email;
    String password;
    String roles; // Assuming roles are passed as a comma-separated string
    String birthDate; // Format: YYYY-MM-DD
    String address;
    String phoneNumber;
}

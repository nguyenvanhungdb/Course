package Project.com.example.onlineCourse.application.dto.response.course;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.sql.Timestamp;
import java.util.Optional;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ApiResponse<T> {
  String message;
  int statusCode;
  String code;
  T data;
  Optional<Timestamp> timestamp;
}

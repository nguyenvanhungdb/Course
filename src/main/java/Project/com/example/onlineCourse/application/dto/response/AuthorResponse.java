package Project.com.example.onlineCourse.application.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class AuthorResponse {
  Long id;
  String name;
  int totalCourse;
  String introduce;
  LocalDateTime createdAt;
  LocalDateTime updatedAt;
  Long createdBy;
  Long updatedBy;
  Long userId;
  List<Long> courseIds;
}

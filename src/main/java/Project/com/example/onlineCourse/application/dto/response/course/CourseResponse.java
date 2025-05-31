package Project.com.example.onlineCourse.application.dto.response.course;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class CourseResponse {
  Long id;
  String name;
  String description;
  String instructor;
  BigDecimal price;
  Integer duration;
  String category;
  String status;
  LocalDateTime createdAt;
  LocalDateTime updatedAt;
}

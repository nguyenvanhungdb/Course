package Project.com.example.onlineCourse.application.dto.request.course;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CourseRequest {
  String name;
  String description;
  String courseType;
  String instructor;
  BigDecimal price;
  int duration;
//  String courseType;
  int averageRating;
}

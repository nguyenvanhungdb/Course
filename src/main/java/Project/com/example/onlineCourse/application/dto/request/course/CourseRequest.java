package Project.com.example.onlineCourse.application.dto.request.course;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.sql.Blob;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CourseRequest {
  String name;
  String description;
  Long courseTypeId;
  Long courseLevelId;
  List<Long> authorIds;
  List<Long> tagIds;
  List<Long> faqIds;
  int isSequential;
  BigDecimal price;
  Blob thumbnail;
  int duration;
  int averageRating;
}

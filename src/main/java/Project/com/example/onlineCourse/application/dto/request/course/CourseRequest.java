package Project.com.example.onlineCourse.application.dto.request.course;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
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
  @NotBlank
  @Size(min = 1, max = 255, message = "Course name must be between 1 and 155 characters")
  String name;

  @NotBlank
  @Size(min = 1, max = 255, message = "Course name must be between 1 and 155 characters")
  String description;

  @NotNull
  Long courseTypeId;

  @NotNull
  Long courseLevelId;

  @NotNull(message = "Author IDs cannot be null")
  List<Long> authorIds;

  @NotNull(message = "tag IDs cannot be null")
  List<Long> tagIds;

  List<Long> faqIds;

  @NotNull(message = "topic IDs cannot be null")
  List<Long> topicIds;

  @NotNull(message = "isSequential cannot be null")
  int isSequential;
  BigDecimal price;
  String thumbnail;
  int duration;
  int averageRating;
}

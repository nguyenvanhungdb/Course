package Project.com.example.onlineCourse.application.dto.request.course_package;

import Project.com.example.onlineCourse.domain.enums.ResultStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class CoursePackageRequest {

  @NotNull
  @Size(min = 1, max = 255, message = "Name must be between 1 and 255 characters")
  String name;

  @NotNull
  @Size(min = 1, max = 255, message = "Description must be between 1 and 255 characters")
  String description;

  @NotNull
  ResultStatus isVip;
}

package Project.com.example.onlineCourse.application.dto.request.course_feedback;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class CourseFeedbackRequest {

  @Min(1)
  @Max(5)
  int rating;

  @NotNull
  Long courseId;

  @NotNull
  Long userId;
}

package Project.com.example.onlineCourse.application.dto.request.course_note;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class CourseNoteRequest {

  @Size(min = 1, max = 255, message = "Title must be between 1 and 255 characters")
  @NotBlank
  String title;

  @Size(min = 1, message = "Text must be at least 1 character")
  @NotBlank
  String text;

  int timeCourse;
  LocalDateTime createdAt;
  LocalDateTime updatedAt;

  @NotNull
  Long userId;

  @NotNull
  Long sectionId;
}

package Project.com.example.onlineCourse.application.dto.request.section;

import Project.com.example.onlineCourse.domain.enums.SectionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SectionRequest {

  @NotBlank
  @NotNull
  @Size(min = 1, max = 255, message = "Section must be between 1 and 255 characters")
  String name;

  @NotNull(message = "Section type cannot be null")
  SectionType type;

  int position;

  @NotNull(message = "Course ID cannot be null")
  Long courseId;

  Long lectureQuestionId;
  Long lectureSlideId;
  Long lectureVideoId;
  Long courseNoteId;
}

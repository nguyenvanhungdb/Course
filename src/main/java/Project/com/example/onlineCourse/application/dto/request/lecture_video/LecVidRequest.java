package Project.com.example.onlineCourse.application.dto.request.lecture_video;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class LecVidRequest {
  @NotBlank
  @NotNull
  @Size(min = 1, max = 255, message = "Question must be between 1 and 255 characters")
  String name;

  @NotBlank
  @NotNull
  @Size(min = 1, max = 255, message = "Question must be between 1 and 255 characters")
  String description;

  @NotBlank
  @NotNull
  String thumbnailUrl;

  String fileName;
  String fileType;

  @NotNull
  @NotBlank
  String downloadUrl;

  int position;
  int duration;

  @NotNull(message = "sectionId must not be null")
  Long sectionId;
  
  Long LectureQuestionId;
  Long LectureSlideId;
}

package Project.com.example.onlineCourse.application.dto.request.video_question_situation;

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
public class VidQuesSituaRequest {

  @NotBlank
  @NotNull
  @Size(min = 1, max = 255, message = "Title must be between 1 and 255 characters")
  String title;

  @NotBlank
  @NotNull
  @Size(min = 1, max = 255, message = "Title must be between 1 and 255 characters")
  String description;

  String colorThumbnail;
  int timeAppear;

  Long lectureVideoId;
  Long lectureSlideId;
}

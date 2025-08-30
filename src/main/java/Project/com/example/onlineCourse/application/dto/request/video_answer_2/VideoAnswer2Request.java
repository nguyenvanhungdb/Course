package Project.com.example.onlineCourse.application.dto.request.video_answer_2;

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
public class VideoAnswer2Request {
  @NotNull
  @NotBlank
  @Size(min = 1, max = 255, message = "Answer must be between 1 and 255 characters")
  String answer;

  Long videoQuestionId;
}

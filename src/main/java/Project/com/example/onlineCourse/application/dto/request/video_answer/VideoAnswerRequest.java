package Project.com.example.onlineCourse.application.dto.request.video_answer;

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
public class VideoAnswerRequest {
  @NotBlank
  @NotNull
  @Size(min = 1, max = 255, message = "Question must be between 1 and 255 characters")
  String question;

  @NotBlank
  @NotNull
  @Size(min = 1, max = 255, message = "Description must be between 1 and 255 characters")
  String description;

  @NotBlank
  @NotNull
  @Size(min = 1, max = 255, message = "Answer must be between 1 and 255 characters")
  String answer_1;

  @NotBlank
  @NotNull
  @Size(min = 1, max = 255, message = "Answer must be between 1 and 255 characters")
  String answer_2;

  @NotNull
  int corAnswer;

  @NotNull
  Long videoQuestionSituationId;
}

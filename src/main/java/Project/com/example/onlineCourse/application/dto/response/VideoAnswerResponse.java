package Project.com.example.onlineCourse.application.dto.response;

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
public class VideoAnswerResponse {
  Long id;
  String question;
  String description;
  String answer_1;
  String answer_2;
  int corAnswer;
  Long videoQuestionSituationId;
}

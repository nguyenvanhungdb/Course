package Project.com.example.onlineCourse.application.dto.response;

import Project.com.example.onlineCourse.domain.enums.ResultStatus;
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
public class VidAnsFastResponse {
  Long id;
  String answer;
  String image;
  String fileName;
  String fileType;
  String downloadUrl;
  ResultStatus status;
  Long videoQuestionFastId;
}

package Project.com.example.onlineCourse.application.dto.response;

import jakarta.validation.constraints.NotBlank;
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
public class VidQuesFastResponse {
  Long id;
  String question;
  String image;
  String fileName;
  String fileType;
  String downloadUrl;
  String resCorrect;
  String resFalse;
  int skipTime;
  int timeAppear;
  Long lectureVideoId;
  Long lectureSlideId;
}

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
public class VidVoiceResponse {
  Long id;
  String name;
  String fileName;
  String fileType;
  String downloadUrl;
  Long lectureSlideId;
  Long lectureVideoId;
}

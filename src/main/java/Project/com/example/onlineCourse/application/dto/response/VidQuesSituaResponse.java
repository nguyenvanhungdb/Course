package Project.com.example.onlineCourse.application.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class VidQuesSituaResponse {
  Long id;
  String title;
  String description;
  String colorThumbnail;
  int timeAppear;
  Long lectureVideoId;
  Long lectureSlideId;
}

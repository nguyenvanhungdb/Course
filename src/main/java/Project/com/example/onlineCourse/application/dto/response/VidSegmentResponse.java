package Project.com.example.onlineCourse.application.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class VidSegmentResponse {
  Long id;
  String name;
  LocalDateTime beginAt;
  LocalDateTime endAt;
  Long lectureVideoId;
}

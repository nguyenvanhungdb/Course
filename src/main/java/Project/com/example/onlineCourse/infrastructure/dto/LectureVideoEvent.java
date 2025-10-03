package Project.com.example.onlineCourse.infrastructure.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class LectureVideoEvent {
  Long lectureVideoId;
  Long authorId;
  String fileUrl;
  String status;
}

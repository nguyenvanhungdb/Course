package Project.com.example.onlineCourse.application.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class LecVidResponse {
  Long id;
  String name;
  String description;
  String thumbnailUrl;
  String fileName;
  String fileType;
  String downloadUrl;
  int position;
  int duration;

  Long sectionId;
  Long LectureQuestionId;
  Long LectureSlideId;
}

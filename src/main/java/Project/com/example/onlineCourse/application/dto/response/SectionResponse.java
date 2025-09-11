package Project.com.example.onlineCourse.application.dto.response;

import Project.com.example.onlineCourse.domain.enums.SectionType;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SectionResponse {
  Long id;
  String name;
  SectionType type;
  int position;
  Long courseId;
  List<Long> lectureQuestionIds;
  List<Long> lectureVideoIds;
  List<Long> lectureSlideIds;
  List<Long> courseNoteIds;
}

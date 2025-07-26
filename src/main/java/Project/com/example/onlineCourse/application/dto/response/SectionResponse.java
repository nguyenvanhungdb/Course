package Project.com.example.onlineCourse.application.dto.response;

import Project.com.example.onlineCourse.domain.entity.Course;
import Project.com.example.onlineCourse.domain.enums.SectionType;
import lombok.*;
import lombok.experimental.FieldDefaults;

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
  Course course;
}

package Project.com.example.onlineCourse.application.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class CourseNoteResponse {

  Long id;
  String title;
  String text;
  int timeCourse;
  LocalDateTime createdAt;
  LocalDateTime updatedAt;
  Long userId;
  Long sectionId;
}

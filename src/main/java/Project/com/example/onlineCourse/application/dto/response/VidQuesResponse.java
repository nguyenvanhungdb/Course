package Project.com.example.onlineCourse.application.dto.response;

import Project.com.example.onlineCourse.domain.entity.VideoAnswer2;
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
public class VidQuesResponse {
  Long id;
  String question;
  Long vidQuesSitua1Id;
  VideoAnswer2 videoAnswer2;
}

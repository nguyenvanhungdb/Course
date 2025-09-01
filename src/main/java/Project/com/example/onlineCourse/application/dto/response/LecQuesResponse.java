package Project.com.example.onlineCourse.application.dto.response;

import jakarta.persistence.Lob;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.sql.Blob;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class LecQuesResponse {
  Long id;
  String question;

  @Lob
  Blob image;
  String fileName;
  String fileType;
  String downloadUrl;
  int miniQuesCorrect;
  int limitTime;
  int duration;
  Long sectionId;
}

package Project.com.example.onlineCourse.application.dto.request.lecture_question;

import jakarta.persistence.Lob;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.sql.Blob;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class LecQuesRequest {

  @NotBlank
  @NotNull
  @Size(min = 1, max = 2000, message = "Question must be between 1 and 2000 characters")
  String question;

  @Lob
  Blob image;
  String fileName;
  String fileType;
  String downloadUrl;

  @NotNull
  int miniQuesCorrect;

  @NotNull
  int limitTime;
  int duration;

  @NotNull(message = "sectionId must not be null")
  Long sectionId;
}

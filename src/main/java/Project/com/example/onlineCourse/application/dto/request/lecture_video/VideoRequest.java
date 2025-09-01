package Project.com.example.onlineCourse.application.dto.request.lecture_video;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class VideoRequest {
  @NotNull
  @NotBlank
  String downloadUrl;

  @NotBlank
  @NotNull
  String thumbnailUrl;

  String fileName;
  String fileType;
}

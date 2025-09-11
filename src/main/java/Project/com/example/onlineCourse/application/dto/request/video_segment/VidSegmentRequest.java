package Project.com.example.onlineCourse.application.dto.request.video_segment;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
public class VidSegmentRequest {

  @NotNull
  @Size(min = 1, max = 255, message = "Name must be between 1 and 255 characters")
  String name;

  @NotNull
  LocalDateTime beginAt;

  @NotNull
  LocalDateTime endAt;

  Long lectureVideoId;
}

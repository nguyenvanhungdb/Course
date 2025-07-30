package Project.com.example.onlineCourse.application.dto.request.video_discover;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
public class VidDisRequest {
  @NotBlank
  @NotNull
  @Size(min = 1, max = 255, message = "Text must be between 1 and 255 characters")
  String text;

  String attachImage;
  String fileName;
  String fileType;
  String downloadUrl;
  String textAlight;
  String fontFamily;
  String fontWeight;
  String fontSize;
  String fontColor;
  String textStyle;
  String backgroundColor;
  int timeAppear;

  Long lectureVideoId;
  Long lectureSlideId;
}

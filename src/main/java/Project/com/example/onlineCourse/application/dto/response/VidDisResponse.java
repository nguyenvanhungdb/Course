package Project.com.example.onlineCourse.application.dto.response;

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
public class VidDisResponse {
  Long id;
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

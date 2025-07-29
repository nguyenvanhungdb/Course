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
public class LecSlideResponse {
  Long id;
  String name;

  String layout;
  String backgroundColor;

  String backgroundImage;

  String thumbnailSlide;
  String fileNameBG;
  String fileTypeBG;
  String downloadUrlBG;
  String fileNameThumb;
  String fileTypeThumb;
  String downloadUrlThumb;

  Long sectionId;
}

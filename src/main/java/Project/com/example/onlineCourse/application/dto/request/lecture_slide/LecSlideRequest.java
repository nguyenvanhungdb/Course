package Project.com.example.onlineCourse.application.dto.request.lecture_slide;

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
public class LecSlideRequest {

  @NotBlank
  @NotNull
  @Size(min = 1, max = 255, message = "Question must be between 1 and 255 characters")
  String name;

  @NotNull
  String layout;

  @NotNull
  String backgroundColor;

  @NotNull
  String backgroundImage;

  @NotNull
  String thumbnailSlide;

  String fileNameBG;
  String fileTypeBG;
  String downloadUrlBG;
  String fileNameThumb;
  String fileTypeThumb;
  String downloadUrlThumb;

  Long sectionId;
}

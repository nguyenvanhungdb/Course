package Project.com.example.onlineCourse.domain.utils.mapper.helper.vidVoice;

import Project.com.example.onlineCourse.domain.entity.LectureSlide;
import Project.com.example.onlineCourse.domain.entity.LectureVideo;
import org.mapstruct.Named;
import org.springframework.stereotype.Component;

@Component
public class VidVoiceMapperHelper {

  @Named("mapLectureSlide")
  public LectureSlide mapLectureSlide(Long id) {
    if (id == null) return null;
    LectureSlide slide = new LectureSlide();
    slide.setId(id);
    return slide;
  }

  @Named("mapLectureVideo")
  public LectureVideo mapLectureVideo(Long id) {
    if (id == null) return null;
    LectureVideo video = new LectureVideo();
    video.setId(id);
    return video;
  }
}

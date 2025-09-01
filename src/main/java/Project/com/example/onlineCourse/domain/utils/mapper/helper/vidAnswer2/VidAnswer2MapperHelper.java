package Project.com.example.onlineCourse.domain.utils.mapper.helper.vidAnswer2;

import Project.com.example.onlineCourse.domain.entity.VideoQuestion;
import org.mapstruct.Named;
import org.springframework.stereotype.Component;

@Component
public class VidAnswer2MapperHelper {

  @Named("toVideoQuestion")
  public VideoQuestion toVideoQuestion(Long videoQuestionId) {
    VideoQuestion videoQuestion = new VideoQuestion();
    videoQuestion.setId(videoQuestionId);
    return videoQuestion;
  }
}

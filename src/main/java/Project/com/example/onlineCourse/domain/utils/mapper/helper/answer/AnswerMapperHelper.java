package Project.com.example.onlineCourse.domain.utils.mapper.helper.answer;

import Project.com.example.onlineCourse.domain.entity.LectureQuestion;
import org.mapstruct.Named;
import org.springframework.stereotype.Component;

@Component
public class AnswerMapperHelper {

  @Named("mapLectureQuestion")
  public LectureQuestion mapLectureQuestion(Long id) {
    if (id == null) return null;
    LectureQuestion question = new LectureQuestion();
    question.setId(id);
    return question;
  }
}

package Project.com.example.onlineCourse.domain.utils.mapper.helper.lecQuestion;

import Project.com.example.onlineCourse.application.dto.request.lecture_question.LecQuesRequest;
import Project.com.example.onlineCourse.application.dto.response.LecQuesResponse;
import Project.com.example.onlineCourse.domain.entity.LectureQuestion;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = {LecQuesMapperHelper.class})
public interface LecQuesMapper {
  LectureQuestion toLectureQuestion(LecQuesRequest lecQuesRequest);

  @Mapping(source = "section.id", target = "sectionId")
  LecQuesResponse toLecQuesResponse(LectureQuestion lectureQuestion);

  void updateLectureQuestionFromRequest(LecQuesRequest lecQuesRequest, @MappingTarget LectureQuestion lectureQuestion);

  List<LecQuesResponse> toLecQuesResponseList(List<LectureQuestion> lectureQuestions);
}

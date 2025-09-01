package Project.com.example.onlineCourse.domain.utils.mapper.helper.answer;

import Project.com.example.onlineCourse.application.dto.request.answer.AnswerRequest;
import Project.com.example.onlineCourse.application.dto.response.AnswerResponse;
import Project.com.example.onlineCourse.domain.entity.Answer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = AnswerMapperHelper.class)
public interface AnswerMapper {

  @Mapping(source = "lectureQuestionId", target = "lectureQuestion.id")
  Answer toAnswer(AnswerRequest request);

  @Mapping(source = "lectureQuestion.id", target = "lectureQuestionId")
  AnswerResponse toAnswerResponse(Answer answer);

  @Mapping(source = "lectureQuestionId", target = "lectureQuestion", qualifiedByName = "mapLectureQuestion")
  void updateAnswerFromRequest(AnswerRequest request, @MappingTarget Answer answer);

  List<AnswerResponse> toAnswerResponseList(List<Answer> answers);
}

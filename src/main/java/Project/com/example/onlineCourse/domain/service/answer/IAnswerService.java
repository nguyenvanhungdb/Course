package Project.com.example.onlineCourse.domain.service.answer;

import Project.com.example.onlineCourse.application.dto.request.answer.AnswerRequest;
import Project.com.example.onlineCourse.application.dto.response.AnswerResponse;

import java.util.List;

public interface IAnswerService {
  AnswerResponse getAnswerById(Long id);

  AnswerResponse createAnswer(AnswerRequest request);

  AnswerResponse updateAnswer(Long id, AnswerRequest request);

  void deleteAnswer(Long id);

  List<AnswerResponse> getAllByLectureQuestionId(Long lectureQuestionId);
}

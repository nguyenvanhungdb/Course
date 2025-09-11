package Project.com.example.onlineCourse.domain.service.answer;

import Project.com.example.onlineCourse.application.dto.request.answer.AnswerRequest;
import Project.com.example.onlineCourse.application.dto.response.AnswerResponse;
import Project.com.example.onlineCourse.domain.entity.Answer;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.AnswerRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.answer.AnswerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AnswerService implements IAnswerService {
  private final AnswerRepository answerRepository;
  private final AnswerMapper answerMapper;

  @Override
  public AnswerResponse getAnswerById(Long id) {
    Answer answer = answerRepository.findById(id).orElseThrow(() -> new NotFoundException("Answer not found"));
    return answerMapper.toAnswerResponse(answer);
  }

  @Override
  public AnswerResponse createAnswer(AnswerRequest request) {
    Answer answer = answerMapper.toAnswer(request);
    return answerMapper.toAnswerResponse(answerRepository.save(answer));
  }

  @Override
  public AnswerResponse updateAnswer(Long id, AnswerRequest request) {
    Answer answer = answerRepository.findById(id).orElseThrow(() -> new NotFoundException("Answer not found"));
    answerMapper.updateAnswerFromRequest(request, answer);
    return answerMapper.toAnswerResponse(answerRepository.save(answer));
  }

  @Override
  public void deleteAnswer(Long id) {
    Answer answer = answerRepository.findById(id).orElseThrow(() -> new NotFoundException("Answer not found"));
    answerRepository.delete(answer);
  }

  @Override
  public List<AnswerResponse> getAllByLectureQuestionId(Long lectureQuestionId) {
    List<Answer> answers = answerRepository.findAllByLectureQuestionId(lectureQuestionId);
    return answerMapper.toAnswerResponseList(answers);
  }
}

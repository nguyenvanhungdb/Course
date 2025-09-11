package Project.com.example.onlineCourse.domain.service.lecQuesion;

import Project.com.example.onlineCourse.application.dto.request.lecture_question.LecQuesRequest;
import Project.com.example.onlineCourse.application.dto.response.LecQuesResponse;
import Project.com.example.onlineCourse.domain.entity.LectureQuestion;
import Project.com.example.onlineCourse.domain.entity.Section;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.LecQuesRepository;
import Project.com.example.onlineCourse.domain.repository.SectionRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.lecQuestion.LecQuesMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LecQuesService implements ILecQuesService {
  private final LecQuesRepository lecQuesRepository;
  private final LecQuesMapper lecQuesMapper;
  private final SectionRepository sectionRepository;

  @Override
  public LecQuesResponse getLecQuesById(Long id) {
    LectureQuestion lectureQuestion = lecQuesRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Lecture Question not found"));
    return lecQuesMapper.toLecQuesResponse(lectureQuestion);
  }

  @Override
  public LecQuesResponse createLecQues(LecQuesRequest request) {
    LectureQuestion lectureQuestion = lecQuesMapper.toLectureQuestion(request);
    Section section = sectionRepository.findById(request.getSectionId())
            .orElseThrow(() -> new NotFoundException("Section not found"));
    lectureQuestion.setSection(section);
    return lecQuesMapper.toLecQuesResponse(lecQuesRepository.save(lectureQuestion));
  }

  @Override
  public LecQuesResponse updateLecQues(Long id, LecQuesRequest lecQuesRequest) {
    LectureQuestion lectureQuestion = lecQuesRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Lecture Question not found"));
    lecQuesMapper.updateLectureQuestionFromRequest(lecQuesRequest, lectureQuestion);
    return lecQuesMapper.toLecQuesResponse(lecQuesRepository.save(lectureQuestion));
  }

  @Override
  public void deleteLecQues(Long id) {
    LectureQuestion lectureQuestion = lecQuesRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Lecture Question not found"));
    lecQuesRepository.delete(lectureQuestion);
  }

  @Override
  public List<LecQuesResponse> getAllLecQuesBySectionId(Long sectionId) {
    List<LectureQuestion> lectureQuestions = lecQuesRepository.findAllBySectionId(sectionId);
    return lecQuesMapper.toLecQuesResponseList(lectureQuestions);
  }

  @Override
  public List<LecQuesResponse> getAllLecQuesByCourseId(Long courseId) {
    List<LectureQuestion> lectureQuestions = lecQuesRepository.findAllBySectionCourseId(courseId).stream()
            .map(obj -> (LectureQuestion) obj)
            .toList();
    return lecQuesMapper.toLecQuesResponseList(lectureQuestions);
  }


}

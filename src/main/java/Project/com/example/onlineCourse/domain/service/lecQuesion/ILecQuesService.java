package Project.com.example.onlineCourse.domain.service.lecQuesion;

import Project.com.example.onlineCourse.application.dto.request.lecture_question.LecQuesRequest;
import Project.com.example.onlineCourse.application.dto.response.LecQuesResponse;

import java.util.List;

public interface ILecQuesService {
  LecQuesResponse getLecQuesById(Long id);

  LecQuesResponse createLecQues(LecQuesRequest lecQuesRequest);

  LecQuesResponse updateLecQues(Long id, LecQuesRequest lecQuesRequest);

  void deleteLecQues(Long id);

  List<LecQuesResponse> getAllLecQuesBySectionId(Long sectionId);

  List<LecQuesResponse> getAllLecQuesByCourseId(Long courseId);
}

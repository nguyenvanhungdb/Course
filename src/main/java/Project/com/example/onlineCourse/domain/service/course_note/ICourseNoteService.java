package Project.com.example.onlineCourse.domain.service.course_note;

import Project.com.example.onlineCourse.application.dto.request.course_note.CourseNoteRequest;
import Project.com.example.onlineCourse.application.dto.response.CourseNoteResponse;

public interface ICourseNoteService {
  CourseNoteResponse createCourseNote(CourseNoteRequest request);

  CourseNoteResponse updateCourseNote(Long id, CourseNoteRequest request);

  void deleteCourseNote(Long id);

  CourseNoteResponse getCourseNoteById(Long id);

}

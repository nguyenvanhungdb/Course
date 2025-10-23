package Project.com.example.onlineCourse.domain.service.course_note;

import Project.com.example.onlineCourse.application.dto.request.course_note.CourseNoteRequest;
import Project.com.example.onlineCourse.application.dto.response.CourseNoteResponse;
import Project.com.example.onlineCourse.domain.entity.CourseNote;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.CourseNoteRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.course_note.CourseNoteMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CourseNoteService implements ICourseNoteService {
  private final CourseNoteRepository courseNoteRepository;
  private final CourseNoteMapper courseNoteMapper;

  @Override
  public CourseNoteResponse createCourseNote(CourseNoteRequest request) {
    CourseNote courseNote = courseNoteMapper.toCourseNote(request);
    return courseNoteMapper.toCourseNoteResponse(courseNoteRepository.save(courseNote));
  }

  @Override
  public CourseNoteResponse updateCourseNote(Long id, CourseNoteRequest request) {
    CourseNote courseNote = courseNoteRepository.findById(id).orElseThrow(() -> new NotFoundException("Course note not found"));
    courseNoteMapper.updateCourseNoteFromRequest(request, courseNote);
    return courseNoteMapper.toCourseNoteResponse(courseNoteRepository.save(courseNote));
  }

  @Override
  public void deleteCourseNote(Long id) {
    CourseNote courseNote = courseNoteRepository.findById(id).orElseThrow(() -> new NotFoundException("Course note not found"));
    courseNoteRepository.delete(courseNote);
  }

  @Override
  public CourseNoteResponse getCourseNoteById(Long id) {
    CourseNote courseNote = courseNoteRepository.findById(id).orElseThrow(() -> new NotFoundException("Course note not found"));
    return courseNoteMapper.toCourseNoteResponse(courseNote);
  }
}

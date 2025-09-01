package Project.com.example.onlineCourse.domain.service.lecSlide;

import Project.com.example.onlineCourse.application.dto.request.lecture_slide.LecSlideRequest;
import Project.com.example.onlineCourse.application.dto.response.LecSlideResponse;

import java.util.List;

public interface ILecSlideService {
  LecSlideResponse getLecSlideById(Long id);

  LecSlideResponse createLecSlide(LecSlideRequest lecSlideRequest);

  LecSlideResponse updateLecSlide(Long id, LecSlideRequest lecSlideRequest);

  void deleteLecSlide(Long id);

  List<LecSlideResponse> getAllLecSlides();

  List<LecSlideResponse> getAllLecSlidesBySectionId(Long sectionId);

  List<LecSlideResponse> getAllLecSlidesByCourseId(Long courseId);
}

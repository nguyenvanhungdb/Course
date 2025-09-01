package Project.com.example.onlineCourse.domain.service.lecSlide;

import Project.com.example.onlineCourse.application.dto.request.lecture_slide.LecSlideRequest;
import Project.com.example.onlineCourse.application.dto.response.LecSlideResponse;
import Project.com.example.onlineCourse.domain.entity.LectureSlide;
import Project.com.example.onlineCourse.domain.entity.Section;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.LecSlideRepository;
import Project.com.example.onlineCourse.domain.repository.SectionRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.lecSlide.LecSlideMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LecSlideService implements ILecSlideService {
  private final LecSlideRepository lecSlideRepository;
  private final LecSlideMapper lecSlideMapper;
  private final SectionRepository sectionRepository;


  @Override
  public LecSlideResponse getLecSlideById(Long id) {
    LectureSlide lectureSlide = lecSlideRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("LecSlide not found"));
    return lecSlideMapper.toLecSlideResponse(lectureSlide);
  }

  @Override
  public LecSlideResponse createLecSlide(LecSlideRequest request) {
    LectureSlide lectureSlide = lecSlideMapper.toLectureSlide(request);
    Section section = sectionRepository.findById(request.getSectionId())
            .orElseThrow(() -> new NotFoundException("Section not found"));
    lectureSlide.setSection(section);
    return lecSlideMapper.toLecSlideResponse(lecSlideRepository.save(lectureSlide));
  }

  @Override
  public LecSlideResponse updateLecSlide(Long id, LecSlideRequest request) {
    LectureSlide lectureSlide = lecSlideRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("LecSlide not found"));
    if (request.getSectionId() != null) {
      Section section = sectionRepository.findById(request.getSectionId())
              .orElseThrow(() -> new NotFoundException("Section not found"));
      lectureSlide.setSection(section);
    }
    lecSlideMapper.updateLectureSlideFromRequest(request, lectureSlide);
    return lecSlideMapper.toLecSlideResponse(lecSlideRepository.save(lectureSlide));
  }

  @Override
  public void deleteLecSlide(Long id) {
    LectureSlide lectureSlide = lecSlideRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("LecSlide not found"));
    lecSlideRepository.delete(lectureSlide);
  }

  @Override
  public List<LecSlideResponse> getAllLecSlides() {
    List<LectureSlide> lectureSlides = lecSlideRepository.findAll();
    return lecSlideMapper.toLecSlideResponseList(lectureSlides);
  }

  @Override
  public List<LecSlideResponse> getAllLecSlidesBySectionId(Long sectionId) {
    List<LectureSlide> lectureSlides = lecSlideRepository.findAllBySectionId(sectionId);
    if (lectureSlides.isEmpty()) {
      throw new NotFoundException("No lecture slides found for the given section ID");
    }
    return lecSlideMapper.toLecSlideResponseList(lectureSlides);
  }

  @Override
  public List<LecSlideResponse> getAllLecSlidesByCourseId(Long courseId) {
    List<LectureSlide> lectureSlides = lecSlideRepository.findAllBySection_CourseId(courseId);
    return lecSlideMapper.toLecSlideResponseList(lectureSlides);
  }
}

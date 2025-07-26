package Project.com.example.onlineCourse.domain.service.section;

import Project.com.example.onlineCourse.application.dto.request.section.SectionRequest;
import Project.com.example.onlineCourse.application.dto.response.SectionResponse;
import Project.com.example.onlineCourse.domain.entity.Course;
import Project.com.example.onlineCourse.domain.entity.Section;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.CourseRepository;
import Project.com.example.onlineCourse.domain.repository.SectionRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.section.SectionMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SectionService implements ISectionService {
  private final SectionRepository sectionRepository;
  private final SectionMapper sectionMapper;
  private final CourseRepository courseRepository;

  @Transactional
  @Override
  public SectionResponse create(SectionRequest request) {
    Course course = courseRepository.findById(request.getCourseId())
            .orElseThrow(() -> new NotFoundException("Course not found"));
    Section section = sectionMapper.toSection(request);
    section.setCourse(course);
    return sectionMapper.toSectionResponse(sectionRepository.save(section));
  }

  @Transactional
  @Override
  public void deleteById(Long id) {
    Section section = sectionRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Section not found"));
    sectionRepository.delete(section);
  }

  @Override
  public SectionResponse updateById(Long id, SectionRequest request) {
    Section section = sectionRepository.findById(id).orElseThrow(() -> new NotFoundException("Section not found"));
    sectionMapper.updateSectionFromRequest(request, section);
    Section updatedSection = sectionRepository.save(section);
    return sectionMapper.toSectionResponse(updatedSection);
  }

  @Override
  public SectionResponse getBySectionId(Long id) {
    Section section = sectionRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Section not found"));
    return sectionMapper.toSectionResponse(section);
  }

  @Override
  public List<SectionResponse> getAllSectionsByCourseId(Long courseId) {
    List<Section> sectionList = sectionRepository.findAllByCourseId(courseId);
    return sectionMapper.toSectionResponseList(sectionList);
  }
}


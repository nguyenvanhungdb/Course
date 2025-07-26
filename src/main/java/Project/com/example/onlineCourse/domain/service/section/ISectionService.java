package Project.com.example.onlineCourse.domain.service.section;


import Project.com.example.onlineCourse.application.dto.request.section.SectionRequest;
import Project.com.example.onlineCourse.application.dto.response.SectionResponse;

import java.util.List;

public interface ISectionService {
  SectionResponse create(SectionRequest request);

  void deleteById(Long id);

  SectionResponse updateById(Long id, SectionRequest request);

  SectionResponse getBySectionId(Long id);

  List<SectionResponse> getAllSectionsByCourseId(Long courseId);
}

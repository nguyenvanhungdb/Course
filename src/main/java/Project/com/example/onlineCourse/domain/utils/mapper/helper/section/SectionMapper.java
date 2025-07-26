package Project.com.example.onlineCourse.domain.utils.mapper.helper.section;

import Project.com.example.onlineCourse.application.dto.request.section.SectionRequest;
import Project.com.example.onlineCourse.application.dto.response.SectionResponse;
import Project.com.example.onlineCourse.domain.entity.Section;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = {SectionMapperHelper.class})
public interface SectionMapper {
  Section toSection(SectionRequest sectionRequest);

  SectionResponse toSectionResponse(Section section);

  void updateSectionFromRequest(SectionRequest request, @MappingTarget Section section);

  List<SectionResponse> toSectionResponseList(List<Section> sections);
}

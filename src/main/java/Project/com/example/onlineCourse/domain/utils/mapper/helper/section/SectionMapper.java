package Project.com.example.onlineCourse.domain.utils.mapper.helper.section;

import Project.com.example.onlineCourse.application.dto.request.section.SectionRequest;
import Project.com.example.onlineCourse.application.dto.response.SectionResponse;
import Project.com.example.onlineCourse.domain.entity.Section;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = {SectionMapperHelper.class})
public interface SectionMapper {

  @Mapping(source = "courseId", target = "course.id")
  @Mapping(source = "lectureQuestionId", target = "lectureQuestions", qualifiedByName = "mapQuestionIdToEntities")
  @Mapping(source = "lectureSlideId", target = "lectureSlides", qualifiedByName = "mapSlideIdToEntities")
  @Mapping(source = "lectureVideoId", target = "lectureVideos", qualifiedByName = "mapVideoIdToEntities")
  @Mapping(source = "courseNoteId", target = "courseNotes", qualifiedByName = "mapNoteIdToEntities")
  Section toSection(SectionRequest sectionRequest);

  @Mapping(source = "course.id", target = "courseId")
  @Mapping(source = "lectureQuestions", target = "lectureQuestionIds", qualifiedByName = "mapQuestionsToIds")
  @Mapping(source = "lectureSlides", target = "lectureSlideIds", qualifiedByName = "mapSlidesToIds")
  @Mapping(source = "lectureVideos", target = "lectureVideoIds", qualifiedByName = "mapVideosToIds")
  @Mapping(source = "courseNotes", target = "courseNoteIds", qualifiedByName = "mapNotesToIds")
  SectionResponse toSectionResponse(Section section);

  void updateSectionFromRequest(SectionRequest request, @MappingTarget Section section);

  List<SectionResponse> toSectionResponseList(List<Section> sections);
}


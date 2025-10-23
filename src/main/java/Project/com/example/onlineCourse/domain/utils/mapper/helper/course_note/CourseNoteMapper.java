package Project.com.example.onlineCourse.domain.utils.mapper.helper.course_note;

import Project.com.example.onlineCourse.application.dto.request.course_note.CourseNoteRequest;
import Project.com.example.onlineCourse.application.dto.response.CourseNoteResponse;
import Project.com.example.onlineCourse.domain.entity.CourseNote;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = CourseNoteMapperHelper.class)
public interface CourseNoteMapper {

  @Mapping(source = "userId", target = "user.id")
  @Mapping(source = "sectionId", target = "section.id")
  CourseNote toCourseNote(CourseNoteRequest request);

  @Mapping(source = "user.id", target = "userId")
  @Mapping(source = "section.id", target = "sectionId")
  CourseNoteResponse toCourseNoteResponse(CourseNote courseNote);

  @Mapping(source = "userId", target = "user.id")
  @Mapping(source = "sectionId", target = "section.id")
  void updateCourseNoteFromRequest(CourseNoteRequest request, @MappingTarget CourseNote courseNote);
}

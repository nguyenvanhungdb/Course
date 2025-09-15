package Project.com.example.onlineCourse.domain.utils.mapper.helper.author;

import Project.com.example.onlineCourse.application.dto.request.author.AuthorRequest;
import Project.com.example.onlineCourse.application.dto.response.AuthorResponse;
import Project.com.example.onlineCourse.domain.entity.Author;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = {AuthorMapperHelper.class})
public interface AuthorMapper {

  @Mapping(source = "user.id", target = "userId")
  @Mapping(source = "coursesAuthors", target = "courseIds", qualifiedByName = "mapCoursesAuthorsToCourseIds")
  AuthorResponse toAuthorResponse(Author author);

  @Mapping(source = "userId", target = "user.id")
  @Mapping(source = "courseIds", target = "coursesAuthors", qualifiedByName = "mapCourseIdsToCoursesAuthors")
  Author toAuthor(AuthorRequest request);

  @Mapping(source = "userId", target = "user.id")
  @Mapping(source = "courseIds", target = "coursesAuthors", qualifiedByName = "mapCourseIdsToCoursesAuthors")
  void updateAuthorFromRequest(AuthorRequest request, @MappingTarget Author author);

  List<AuthorResponse> toAuthorResponseList(List<Author> authors);
}

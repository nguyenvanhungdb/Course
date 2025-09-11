package Project.com.example.onlineCourse.domain.utils.mapper.helper.author;

import Project.com.example.onlineCourse.application.dto.request.author.AuthorRequest;
import Project.com.example.onlineCourse.application.dto.response.AuthorResponse;
import Project.com.example.onlineCourse.domain.entity.Author;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = {AuthorMapperHelper.class})
public interface AuthorMapper {

  
  AuthorResponse toAuthorResponse(Author author);

  Author toAuthor(AuthorRequest request);

  void updateAuthorFromRequest(AuthorRequest request, @MappingTarget Author author);

  List<AuthorResponse> toAuthorResponseList(List<Author> authors);
}

package Project.com.example.onlineCourse.domain.service.author;

import Project.com.example.onlineCourse.application.dto.request.author.AuthorRequest;
import Project.com.example.onlineCourse.application.dto.response.AuthorResponse;

import java.util.List;

public interface IAuthorService {
  AuthorResponse getAuthorById(Long id);

  AuthorResponse createAuthor(AuthorRequest request);

  AuthorResponse updateAuthor(Long id, AuthorRequest request);

  void deleteAuthor(Long id);

  List<AuthorResponse> getAllAuthorByCourseId(Long courseId);
}

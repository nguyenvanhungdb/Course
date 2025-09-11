package Project.com.example.onlineCourse.domain.service.author;

import Project.com.example.onlineCourse.application.dto.request.author.AuthorRequest;
import Project.com.example.onlineCourse.application.dto.response.AuthorResponse;
import Project.com.example.onlineCourse.domain.entity.Author;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.AuthorRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.author.AuthorMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorService implements IAuthorService {
  private final AuthorRepository authorRepository;
  private final AuthorMapper authorMapper;

  @Override
  public AuthorResponse getAuthorById(Long id) {
    Author author = authorRepository.findById(id).orElseThrow(() -> new NotFoundException("Author not found"));
    return authorMapper.toAuthorResponse(author);
  }

  @Override
  public AuthorResponse createAuthor(AuthorRequest request) {
    Author author = authorMapper.toAuthor(request);
    return authorMapper.toAuthorResponse(authorRepository.save(author));
  }

  @Override
  public AuthorResponse updateAuthor(Long id, AuthorRequest request) {
    Author author = authorRepository.findById(id).orElseThrow(() -> new NotFoundException("Author not found"));
    authorMapper.updateAuthorFromRequest(request, author);
    return authorMapper.toAuthorResponse(authorRepository.save(author));
  }

  @Override
  public void deleteAuthor(Long id) {
    Author author = authorRepository.findById(id).orElseThrow(() -> new NotFoundException("Author not found"));
    authorRepository.delete(author);
  }

  @Override
  public List<AuthorResponse> getAllAuthorByCourseId(Long courseId) {
    List<Author> authors = authorRepository.findAllByCoursesAuthorsId(courseId);
    return authorMapper.toAuthorResponseList(authors);
  }
}

package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.author.AuthorRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.AuthorResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.author.AuthorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/authors")
public class AuthorController {
  private final AuthorService authorService;
  private final ResponseFactory responseFactory;

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createAuthor(@RequestBody @Valid AuthorRequest request) {
    AuthorResponse response = authorService.createAuthor(request);
    return responseFactory.successResponseFactory(response, "create author success", 201);
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getAuthorById(@PathVariable Long id) {
    AuthorResponse response = authorService.getAuthorById(id);
    return responseFactory.successResponseFactory(response, "get author by id success", 200);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateAuthor(@PathVariable Long id, @RequestBody @Valid AuthorRequest request) {
    AuthorResponse response = authorService.updateAuthor(id, request);
    return responseFactory.successResponseFactory(response, "update author success", 200);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteAuthor(@PathVariable Long id) {
    authorService.deleteAuthor(id);
    return responseFactory.successResponseFactory(null, "delete author success", 200);
  }

  //TODO: get all authors by course id, need to check carefully
  @GetMapping("/course/{id}")
  public ResponseEntity<ApiResponse<Object>> getAllAuthorByCourseId(@PathVariable Long id) {
    AuthorResponse response = authorService.getAuthorById(id);
    return responseFactory.successResponseFactory(response, "get all authors by course id success", 200);
  }
}

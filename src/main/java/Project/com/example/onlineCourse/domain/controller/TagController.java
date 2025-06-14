package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.Tag.TagRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.domain.entity.Tag;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.tag.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.Set;

@RestController
@RequestMapping("${api.prefix}/tags")
@RequiredArgsConstructor
public class TagController {
  private final ResponseFactory responseFactory;
  private final TagService tagService;

  @GetMapping("")
  public ResponseEntity<ApiResponse<Object>> getTags() {
    Set<Tag> tags = tagService.getTags();
    return responseFactory.successResponseFactory(tags, "get tags success", HttpStatus.CREATED.value(), Optional.of(HttpStatus.CREATED.value()));
  }

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createTag(@RequestBody TagRequest tagRequest) {
    Tag tag = tagService.createTag(tagRequest.getName());
    return responseFactory.successResponseFactory(tag, "create tag success", HttpStatus.OK.value(), Optional.of(HttpStatus.CREATED.value()));
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateTag(@RequestBody TagRequest tagRequest, @PathVariable Long id) {
    Tag tag = tagService.updateTag(tagRequest, id);
    return responseFactory.successResponseFactory(tag, "update tag success", HttpStatus.OK.value(), Optional.of(HttpStatus.CREATED.value()));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteTag(@PathVariable Long id) {
    tagService.deleteTag(id);
    return responseFactory.successResponseFactory(null, "delete tag success", HttpStatus.OK.value(), Optional.of(HttpStatus.CREATED.value()));
  }
}

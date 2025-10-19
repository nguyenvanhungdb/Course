package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.comment_reaction.ComReactRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.ComReactResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.comment_reaction.ComReactService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/comment-reaction")
public class ComReactController {
  private final ComReactService comReactService;
  private final ResponseFactory responseFactory;

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> addCommentReaction(@RequestBody @Valid ComReactRequest request) {
    ComReactResponse response = comReactService.addCommentReaction(request);
    return responseFactory.successResponseFactory(response, "add comment reaction success", 200);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateCommentReaction(@PathVariable Long id, @RequestBody @Valid ComReactRequest request) {
    ComReactResponse response = comReactService.updateCommentReaction(id, request);
    return responseFactory.successResponseFactory(response, "update comment reaction success", 200);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteCommentReaction(@PathVariable Long id) {
    comReactService.deleteCommentReaction(id);
    return responseFactory.successResponseFactory(null, "delete comment reaction success", 200);
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getCommentReactionById(@PathVariable Long id) {
    ComReactResponse response = comReactService.getCommentReactionById(id);
    return responseFactory.successResponseFactory(response, "get comment reaction success", 200);
  }

  @GetMapping("/comment/{id}")
  public ResponseEntity<ApiResponse<Object>> getAllCommentReactionByCommentId(@PathVariable Long id) {
    List<ComReactResponse> responses = comReactService.getAllCommentReactionByCommentId(id);
    return responseFactory.successResponseFactory(responses, "add comment reaction success", 200);
  }

}

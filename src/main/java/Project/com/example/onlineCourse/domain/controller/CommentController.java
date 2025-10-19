package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.comment.CommentRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.CommentResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.comment.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("${api.prefix}/comments")
public class CommentController {
  private final CommentService commentService;
  private final ResponseFactory responseFactory;

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createComment(@RequestBody @Valid CommentRequest request) {
    CommentResponse response = commentService.createComment(request);
    return responseFactory.successResponseFactory(response, "create comment success", 201);
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getCommentById(@PathVariable Long id) {
    CommentResponse response = commentService.getCommentById(id);
    return responseFactory.successResponseFactory(response, "get comment success", 200);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateComment(@PathVariable Long id, @RequestBody @Valid CommentRequest request) {
    CommentResponse response = commentService.updateComment(id, request);
    return responseFactory.successResponseFactory(response, "update comment success", 200);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteComment(@PathVariable Long id) {
    commentService.deleteComment(id);
    return responseFactory.successResponseFactory(null, "delete comment success", 200);
  }

  @PutMapping("/{id}/banned")
  public ResponseEntity<ApiResponse<Object>> bannedComment(@PathVariable Long id) {
    CommentResponse response = commentService.bannedComment(id);
    return responseFactory.successResponseFactory(response, "banned comment success", 200);
  }

  @PutMapping("/{id}/restore")
  public ResponseEntity<ApiResponse<Object>> restoreComment(@PathVariable Long id) {
    CommentResponse response = commentService.restoreComment(id);
    return responseFactory.successResponseFactory(response, "restore comment success", 200);
  }

  @PutMapping("/{id}/pinned")
  public ResponseEntity<ApiResponse<Object>> pinnedComment(@PathVariable Long id) {
    CommentResponse response = commentService.pinnedComment(id);
    return responseFactory.successResponseFactory(response, "pinned comment success", 200);
  }
}

package Project.com.example.onlineCourse.domain.service.comment;

import Project.com.example.onlineCourse.application.dto.request.comment.CommentRequest;
import Project.com.example.onlineCourse.application.dto.response.CommentResponse;

public interface ICommentService {
  CommentResponse createComment(CommentRequest request);

  CommentResponse updateComment(Long id, CommentRequest request);

  void deleteComment(Long id);

  CommentResponse getCommentById(Long id);

  CommentResponse bannedComment(Long id);

  CommentResponse restoreComment(Long id);

  CommentResponse pinnedComment(Long id);
}

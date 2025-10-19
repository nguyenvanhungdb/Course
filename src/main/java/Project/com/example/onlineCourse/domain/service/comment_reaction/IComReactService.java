package Project.com.example.onlineCourse.domain.service.comment_reaction;

import Project.com.example.onlineCourse.application.dto.request.comment_reaction.ComReactRequest;
import Project.com.example.onlineCourse.application.dto.response.ComReactResponse;

import java.util.List;

public interface IComReactService {

  ComReactResponse addCommentReaction(ComReactRequest request);

  ComReactResponse updateCommentReaction(Long id, ComReactRequest request);

  void deleteCommentReaction(Long id);

  ComReactResponse getCommentReactionById(Long id);

  List<ComReactResponse> getAllCommentReactionByCommentId(Long commentId);

}

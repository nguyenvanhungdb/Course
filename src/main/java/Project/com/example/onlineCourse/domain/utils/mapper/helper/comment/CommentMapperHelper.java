package Project.com.example.onlineCourse.domain.utils.mapper.helper.comment;

import Project.com.example.onlineCourse.domain.entity.Comment;
import Project.com.example.onlineCourse.domain.entity.CommentReaction;
import org.mapstruct.Named;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CommentMapperHelper {

  @Named("mapLongToCommentReactions")
  public List<CommentReaction> mapLongToCommentReactions(Long id) {
    if (id == null) {
      return null;
    }
    CommentReaction commentReaction = new CommentReaction();
    commentReaction.setId(id);
    return List.of(commentReaction);
  }

  @Named("mapLongToChildComments")
  public List<Comment> mapLongToChildComments(Long id) {
    if (id == null) {
      return null;
    }
    Comment comment = new Comment();
    comment.setId(id);
    return List.of(comment);
  }

  @Named("mapCommentReactionsToLong")
  public List<Long> mapCommentReactionsToLong(List<CommentReaction> commentReactions) {
    if (commentReactions == null) {
      return null;
    }
    return commentReactions.stream().map(CommentReaction::getId).toList();
  }

  @Named("mapChildCommentsToLong")
  public List<Long> mapChildCommentsToLong(List<Comment> childComments) {
    if (childComments == null) {
      return null;
    }
    return childComments.stream().map(Comment::getId).toList();
  }

}

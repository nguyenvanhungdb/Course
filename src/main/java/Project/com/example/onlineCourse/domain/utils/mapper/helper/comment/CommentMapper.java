package Project.com.example.onlineCourse.domain.utils.mapper.helper.comment;

import Project.com.example.onlineCourse.application.dto.request.comment.CommentRequest;
import Project.com.example.onlineCourse.application.dto.response.CommentResponse;
import Project.com.example.onlineCourse.domain.entity.Comment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = CommentMapperHelper.class)
public interface CommentMapper {

  @Mapping(source = "commentReactionId", target = "commentReactions", qualifiedByName = "mapLongToCommentReactions")
  @Mapping(source = "userId", target = "user.id")
  @Mapping(source = "parentCommentId", target = "parentComment.id")
  @Mapping(source = "courseId", target = "course.id")
  @Mapping(source = "childCommentId", target = "childComments", qualifiedByName = "mapLongToChildComments")
  @Mapping(target = "createdAt", expression = "java(java.time.LocalDateTime.now())")
  @Mapping(target = "updatedAt", expression = "java(java.time.LocalDateTime.now())")
  @Mapping(target = "active", expression = "java(Project.com.example.onlineCourse.domain.enums.ActiveStatus.TRUE)")
  Comment toComment(CommentRequest request);

  @Mapping(source = "commentReactions", target = "commentReactionIds", qualifiedByName = "mapCommentReactionsToLong")
  @Mapping(source = "user.id", target = "userId")
  @Mapping(source = "parentComment.id", target = "parentCommentId")
  @Mapping(source = "course.id", target = "courseId")
  @Mapping(source = "childComments", target = "childCommentIds", qualifiedByName = "mapChildCommentsToLong")
  CommentResponse toCommentResponse(Comment comment);

  @Mapping(target = "updatedAt", expression = "java(java.time.LocalDateTime.now())")
  void updateCommentFromRequest(CommentRequest request, @MappingTarget Comment comment);
}

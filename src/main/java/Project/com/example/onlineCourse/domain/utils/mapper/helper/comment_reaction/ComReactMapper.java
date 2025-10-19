package Project.com.example.onlineCourse.domain.utils.mapper.helper.comment_reaction;

import Project.com.example.onlineCourse.application.dto.request.comment_reaction.ComReactRequest;
import Project.com.example.onlineCourse.application.dto.response.ComReactResponse;
import Project.com.example.onlineCourse.domain.entity.CommentReaction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = ComReactMapperHelper.class)
public interface ComReactMapper {

  @Mapping(source = "commentId", target = "comment.id")
  @Mapping(source = "userId", target = "user.id")
  @Mapping(target = "createdAt", expression = "java(java.time.LocalDateTime.now())")
  @Mapping(target = "updatedAt", expression = "java(java.time.LocalDateTime.now())")
  CommentReaction toCommentReaction(ComReactRequest request);

  @Mapping(source = "comment.id", target = "commentId")
  @Mapping(source = "user.id", target = "userId")
  ComReactResponse toComReactResponse(CommentReaction commentReaction);

  @Mapping(target = "updatedAt", expression = "java(java.time.LocalDateTime.now())")
  void updateCommentReactionFromRequest(ComReactRequest request, @MappingTarget CommentReaction commentReaction);

  List<ComReactResponse> toComReactResponseList(List<CommentReaction> crs);
}

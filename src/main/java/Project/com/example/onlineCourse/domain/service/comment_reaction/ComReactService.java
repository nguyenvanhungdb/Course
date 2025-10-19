package Project.com.example.onlineCourse.domain.service.comment_reaction;

import Project.com.example.onlineCourse.application.dto.request.comment_reaction.ComReactRequest;
import Project.com.example.onlineCourse.application.dto.response.ComReactResponse;
import Project.com.example.onlineCourse.domain.entity.CommentReaction;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.ComReactRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.comment_reaction.ComReactMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ComReactService implements IComReactService {
  private final ComReactRepository comReactRepository;
  private final ComReactMapper comReactMapper;

  @Override
  public ComReactResponse addCommentReaction(ComReactRequest request) {
    CommentReaction cr = comReactMapper.toCommentReaction(request);
    return comReactMapper.toComReactResponse(comReactRepository.save(cr));
  }

  @Override
  public ComReactResponse updateCommentReaction(Long id, ComReactRequest request) {
    CommentReaction cr = comReactRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Comment Reaction not found"));
    comReactMapper.updateCommentReactionFromRequest(request, cr);
    return comReactMapper.toComReactResponse(comReactRepository.save(cr));
  }

  @Override
  public void deleteCommentReaction(Long id) {
    CommentReaction cr = comReactRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Comment Reaction not found"));
    comReactRepository.delete(cr);
  }

  @Override
  public ComReactResponse getCommentReactionById(Long id) {
    CommentReaction cr = comReactRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Comment Reaction not found"));
    return comReactMapper.toComReactResponse(cr);
  }

  @Override
  public List<ComReactResponse> getAllCommentReactionByCommentId(Long commentId) {
    List<CommentReaction> crs = comReactRepository.findAllByCommentId(commentId);
    return comReactMapper.toComReactResponseList(crs);
  }
}

package Project.com.example.onlineCourse.domain.service.comment;

import Project.com.example.onlineCourse.application.dto.request.comment.CommentRequest;
import Project.com.example.onlineCourse.application.dto.response.CommentResponse;
import Project.com.example.onlineCourse.domain.entity.Comment;
import Project.com.example.onlineCourse.domain.enums.ActiveStatus;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.CommentRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.comment.CommentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CommentService implements ICommentService {
  private final CommentRepository commentRepository;
  private final CommentMapper commentMapper;

  @Override
  public CommentResponse createComment(CommentRequest request) {
    Comment cm = commentMapper.toComment(request);
    if (request.getParentCommentId() != null) {
      Comment parentComment = commentRepository
              .findById(request.getParentCommentId()).orElseThrow(() -> new NotFoundException("Parent comment not found"));
      cm.setParentComment(parentComment);
    } else {
      cm.setParentComment(null);
    }
    return commentMapper.toCommentResponse(commentRepository.save(cm));
  }

  @Override
  public CommentResponse updateComment(Long id, CommentRequest request) {
    Comment cm = commentRepository.findById(id).orElseThrow(() -> new NotFoundException("Comment not found"));
    commentMapper.updateCommentFromRequest(request, cm);
    return commentMapper.toCommentResponse(commentRepository.save(cm));
  }

  @Override
  public void deleteComment(Long id) {
    Comment cm = commentRepository.findById(id).orElseThrow(() -> new NotFoundException("Comment not found"));
    commentRepository.delete(cm);
  }

  @Override
  public CommentResponse getCommentById(Long id) {
    Comment cm = commentRepository.findById(id).orElseThrow(() -> new NotFoundException("Comment not found"));
    return commentMapper.toCommentResponse(cm);
  }

  @Override
  public CommentResponse bannedComment(Long id) {
    Comment cm = commentRepository.findById(id).orElseThrow(() -> new NotFoundException("Comment not found"));
    cm.setActive(ActiveStatus.FALSE);
    return commentMapper.toCommentResponse(commentRepository.save(cm));
  }

  @Override
  public CommentResponse restoreComment(Long id) {
    Comment cm = commentRepository.findById(id).orElseThrow(() -> new NotFoundException("Comment not found"));
    cm.setActive(ActiveStatus.TRUE);
    return commentMapper.toCommentResponse(commentRepository.save(cm));
  }

  @Override
  public CommentResponse pinnedComment(Long id) {
    Comment cm = commentRepository.findById(id).orElseThrow(() -> new NotFoundException("Comment not found"));
    cm.setPinnedAt(LocalDateTime.now());
    return commentMapper.toCommentResponse(commentRepository.save(cm));
  }
}

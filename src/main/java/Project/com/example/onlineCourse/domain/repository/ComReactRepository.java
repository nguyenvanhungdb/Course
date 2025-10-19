package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.CommentReaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComReactRepository extends JpaRepository<CommentReaction, Long> {
  List<CommentReaction> findAllByCommentId(Long commentId);
}

package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment, Long> {
}

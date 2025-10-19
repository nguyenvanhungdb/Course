package Project.com.example.onlineCourse.domain.entity;

import Project.com.example.onlineCourse.domain.enums.ReactionStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "comment_reactions", uniqueConstraints = @UniqueConstraint(columnNames = {"comment_id", "user_id"}))
public class CommentReaction {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;

  @ManyToOne
  @JoinColumn(name = "comment_id")
  Comment comment;

  @ManyToOne
  @JoinColumn(name = "user_id")
  User user;

  ReactionStatus reaction;

  LocalDateTime createdAt;
  LocalDateTime updatedAt;
}

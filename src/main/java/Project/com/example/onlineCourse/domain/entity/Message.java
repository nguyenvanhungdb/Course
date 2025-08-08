package Project.com.example.onlineCourse.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "messages")
public class Message {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;

  String content;
  LocalDateTime createdAt;
  LocalDateTime updatedAt;

  Long createdBy;
  Long updatedBy;

  Long senderId;
  Long receiverId;

  @OneToMany(mappedBy = "messages", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  List<UserMessage> userMessage;

  @ManyToOne
  @JoinColumn(name = "group_id", nullable = false)
  Group group;

}

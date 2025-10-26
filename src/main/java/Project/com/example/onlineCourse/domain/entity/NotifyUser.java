package Project.com.example.onlineCourse.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
@Table(name = "notify_users", uniqueConstraints = @UniqueConstraint(columnNames = {"notify_id", "user_id"}))
public class NotifyUser {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;

  @ManyToOne
  @JoinColumn(name = "notify_id")
  Notify notify;

  @ManyToOne
  @JoinColumn(name = "user_id")
  User user;

  boolean isRead = false;
}

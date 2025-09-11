package Project.com.example.onlineCourse.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@RequiredArgsConstructor
@Entity
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
@Table(name = "refresh_tokens")
public class RefreshToken {
  @Id
  @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
  Long id;

  @Column(nullable = false, unique = true, length = 500)
  String token;

  @ManyToOne
  @JoinColumn(name = "user_id")
  User user;

  @Column(nullable = false)
  Instant expireTime;
}

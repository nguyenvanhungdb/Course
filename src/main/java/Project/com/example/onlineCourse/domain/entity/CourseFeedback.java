package Project.com.example.onlineCourse.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "course_feedbacks")
public class CourseFeedback {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;

  int rating;

  @OneToOne
  @JoinColumn(name = "course_id", nullable = false)
  Course course;

  @OneToOne
  @JoinColumn(name = "user_id", nullable = false)
  User user;
}

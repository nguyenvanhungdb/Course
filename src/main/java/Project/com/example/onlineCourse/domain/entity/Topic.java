package Project.com.example.onlineCourse.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "topics")
public class Topic {
  @Id
  Long id;

  String name;
  String description;

  @OneToOne
  @JoinColumn(name = "course_id", nullable = false)
  Course course;
}

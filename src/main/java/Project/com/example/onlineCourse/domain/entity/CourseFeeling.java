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
@Table(name = "course_feelings")
public class CourseFeeling {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;
  int countFelling1;
  int countFelling2;
  int countFelling3;
  int countFelling4;

  @OneToOne
  @JoinColumn(name = "course_id", nullable = false)
  Course course;
}

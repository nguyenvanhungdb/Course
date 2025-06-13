package Project.com.example.onlineCourse.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "course_levels")
public class CourseLevel {
  //  Là trình độ của khoá học (cơ bản, nâng cao, chuyên sâu)
  @Id
  Long id;

  String name;
  String description;

  @OneToOne
  @JoinColumn(name = "course_id", nullable = false)
  Course course;
}

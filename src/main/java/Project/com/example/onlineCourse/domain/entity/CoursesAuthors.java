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
@Table(name = "courses_authors", uniqueConstraints = @UniqueConstraint(columnNames = {"author_id", "course_id"}))
public class CoursesAuthors {
  @Id
  @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
  Long id;

  @ManyToOne
  @JoinColumn(name = "author_id")
  Author author;

  @ManyToOne
  @JoinColumn(name = "course_id")
  Course course;
}

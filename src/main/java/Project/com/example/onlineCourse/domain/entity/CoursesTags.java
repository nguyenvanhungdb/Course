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
@Table(name = "courses_tags")
public class CoursesTags {
  @Id
  @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
  Long id;

  @ManyToOne
  @JoinColumn(name = "course_id")
  Course course;

  @ManyToOne
  @JoinColumn(name = "tag_id")
  Tag tag;
}

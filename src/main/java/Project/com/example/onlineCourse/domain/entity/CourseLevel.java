package Project.com.example.onlineCourse.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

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
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;

  String name;
  String description;

  @OneToMany(mappedBy = "courseLevel", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
  List<Course> courses;
}

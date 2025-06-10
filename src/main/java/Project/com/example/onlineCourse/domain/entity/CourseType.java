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
@Table(name = "course_types")
public class CourseType {
//  Là loại nội dung của khoá học (khoá học ngắn or tiêu chuẩn)

  @Id
  Long id;

  String name;
  String description;

  @OneToOne
  @JoinColumn(name = "course_id", nullable = false)
  Course course;
}

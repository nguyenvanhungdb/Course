package Project.com.example.onlineCourse.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "course_ratings")
public class CourseRating {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;

  int totalRating;
  int totalRating5;
  int totalRating4;
  int totalRating3;
  int totalRating2;
  int totalRating1;
  Double averageRating;

  @OneToOne
  @JoinColumn(name = "course_id", nullable = false)
  Course course;

}

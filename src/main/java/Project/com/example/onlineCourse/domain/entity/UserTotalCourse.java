package Project.com.example.onlineCourse.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
@Table(name = "user_total_courses")
public class UserTotalCourse {
  Long totalFollowers;
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;

  int totalMediaSizeUploaded;
  int totalCourse;
  int totalCourseBasicLearned;
  int totalCourseProLearned;
  int totalCourseCertLearned;
  int totalCourseCompleted;

  @OneToOne
  @JoinColumn(name = "user_id")
  User user;
}

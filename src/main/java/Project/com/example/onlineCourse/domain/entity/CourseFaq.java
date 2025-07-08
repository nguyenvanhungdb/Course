package Project.com.example.onlineCourse.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "course_faqs")
public class CourseFaq {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;
  String question;
  String answer;
  LocalDateTime createdAt;
  LocalDateTime updatedAt;

  @ManyToOne
  @JsonIgnore
  @JoinColumn(name = "course_id")
  Course course;
}

package Project.com.example.onlineCourse.domain.entity;

import Project.com.example.onlineCourse.domain.enums.ResultStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "answers")
public class Answer {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;
  String answer;

  String image;
  String fileName;
  String fileType;
  String downloadUrl;
  ResultStatus status;

  @ManyToOne
  @JoinColumn(name = "lecture_question_id")
  LectureQuestion lectureQuestion;
}

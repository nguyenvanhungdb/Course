package Project.com.example.onlineCourse.domain.entity;

import Project.com.example.onlineCourse.domain.enums.ResultStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Blob;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "video_answer_fasts")
public class VideoAnswerFast {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     Long id;
     String answer;

    @Lob
     Blob image;
     String fileName;
     String fileType;
     String downloadUrl;
     ResultStatus status;

    @ManyToOne
    @JoinColumn(name = "video_question_fast_id")
     VideoQuestionFast videoQuestionFast;
}

package Project.com.example.Studify.model;

import Project.com.example.Studify.enums.ResultStatus;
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
    private Long id;
    private String answer;

    @Lob
    private Blob image;
    private String fileName;
    private String fileType;
    private String downloadUrl;
    private ResultStatus status;

    @ManyToOne
    @JoinColumn(name = "video_question_fast_id")
    private VideoQuestionFast videoQuestionFast;
}

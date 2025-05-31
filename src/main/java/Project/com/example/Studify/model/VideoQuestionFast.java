package Project.com.example.Studify.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Blob;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "video_question_fasts")
public class VideoQuestionFast {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String question;

    @Lob
    private Blob image;
    private String fileName;
    private String fileType;
    private String downloadUrl;

  //  private String status;

    private String resCorrect;
    private String resFalse;
    private int skipTime;
    private int timeAppear;

    @OneToMany(mappedBy = "videoQuestionFast")
    private List<VideoAnswerFast> videoAnswerFast;

    @ManyToOne
    @JoinColumn(name = "lecture_video_id")
    private LectureVideo lectureVideo;

    @ManyToOne
    @JoinColumn(name = "lecture_slide_id")
    private LectureSlide lectureSlide;
}

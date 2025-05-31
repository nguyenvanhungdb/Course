package Project.com.example.Studify.model;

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
@Table(name = "video_answers_1")
public class VideoAnswer1 {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String question;
    private String description;
    private String answer_1;
    private String answer_2;
    private int corAnswer;

    @ManyToOne
    @JoinColumn(name = "vid_ques_id")
    private VideoQuestionSituation1 videoQuestionSituation1;

    @ManyToOne
    @JoinColumn(name = "video_question_id")
    private VideoQuestion videoQuestion;
}

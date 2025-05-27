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
@Table(name = "video_questions")
public class VideoQuestion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String question;

    @ManyToOne
    @JoinColumn(name = "vidQuesSitua1_id")
    private VideoQuestionSituation1 videoQuestionSituation1;

    @OneToOne(mappedBy = "videoQuestion")
    private VideoAnswer2 videoAnswer2;

    private Long vidQuesId;
}

package Project.com.example.onlineCourse.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "video_questions")
public class VideoQuestion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     Long id;
     String question;

    @ManyToOne
    @JoinColumn(name = "vidQuesSitua1_id")
     VideoQuestionSituation1 videoQuestionSituation1;

    @OneToOne(mappedBy = "videoQuestion", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
     VideoAnswer2 videoAnswer2;

//     Long vidQuesId;
    @OneToMany(mappedBy = "videoQuestion", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
     List<VideoAnswer1> videoAnswer1s;
}


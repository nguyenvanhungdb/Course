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
@Table(name = "video_question_situations_1")
public class VideoQuestionSituation1 {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     Long id;
     String title;
     String colorThumbnail;
     int timeAppear;

    @ManyToOne
    @JoinColumn(name = "lecture_video_question_id")
     LectureVideo lectureVideo;

    @OneToMany(mappedBy = "videoQuestionSituation1", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
     List<VideoAnswer1> videoAnswer1s;

    @OneToMany(mappedBy = "videoQuestionSituation1", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
     List<VideoQuestion> videoQuestions;

    @ManyToOne
    @JoinColumn(name = "lecture_slide_question_id")
     LectureSlide lectureSlide;


}

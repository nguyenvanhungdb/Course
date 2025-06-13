package Project.com.example.onlineCourse.domain.entity;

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
@Table(name = "video_voices")
public class VideoVoice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     Long id;
     String name;
     String fileName;
     String fileType;
     String downloadUrl;

    @ManyToOne
    @JoinColumn(name = "lecture_slide_id")
     LectureSlide lectureSlide;

    @ManyToOne
    @JoinColumn(name = "lecture_video_id")
     LectureVideo lectureVideo;
}

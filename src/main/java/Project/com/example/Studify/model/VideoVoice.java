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
@Table(name = "video_voices")
public class VideoVoice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String fileName;
    private String fileType;
    private String downloadUrl;

    @ManyToOne
    @JoinColumn(name = "lecture_slide_id")
    private LectureSlide lectureSlide;

    @ManyToOne
    @JoinColumn(name = "lecture_video_id")
    private LectureVideo lectureVideo;
}

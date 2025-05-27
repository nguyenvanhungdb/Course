package Project.com.example.Studify.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Duration;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "lecture_videos")
public class LectureVideo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private String fileName;
    private String fileType;
    private String downloadUrl;
    private int position;
    private Duration duration;

  //  private String status;

    @ManyToOne
    @JoinColumn(name = "section_id")
    private Section section;

    @OneToMany(mappedBy = "lectureVideo")
    private List<VideoQuestionSituation1> videoQuestionSituation1List;

    @OneToMany(mappedBy = "lectureVideo")
    private List<VideoDiscover> videoDiscovers;

    private Long lecQuesId;

    @ManyToOne
    @JoinColumn(name = "lecture_slide_id")
    private LectureSlide lectureSlide;

    @OneToMany(mappedBy = "lectureVideo")
    private List<VideoVoice> videoVoices;

    @OneToMany(mappedBy = "lectureVideo")
    private List<VideoSegment> videoSegments;
}

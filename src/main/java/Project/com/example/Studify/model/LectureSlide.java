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
@Table(name = "lecture_slides")
public class LectureSlide {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @Lob
    private Blob layout;
    private String backgroundColor;

    @Lob
    private Blob backgroundImage;

    @Lob
    private Blob thumbnailSlide;
    private String fileNameBG;
    private String FileTypeBG;
    private String downloadUrlBG;
    private String fileNameThumb;
    private String fileTypeThumb;
    private String downloadUrlThumb;

   // private String status;

    @ManyToOne
    @JoinColumn(name = "section_id")
    private Section section;

    @OneToMany(mappedBy = "lectureSlide", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<VideoQuestionFast> videoQuestionFast;

    @OneToMany(mappedBy = "lectureSlide", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<VideoQuestionSituation1> videoQuestionSituation1s;

    @OneToMany(mappedBy = "lectureSlide", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<VideoDiscover> videoDiscovers;

    @OneToMany(mappedBy = "lectureSlide", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<LectureVideo> lectureVideos;

    @OneToMany(mappedBy = "lectureSlide", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<VideoVoice> videoVoices;
}

package Project.com.example.Studify.model;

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
@Table(name = "video_discovers")
public class VideoDiscover {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String text;

    @Lob
    private Blob attachImage;
    private String fileName;
    private String fileType;
    private String downloadUrl;
    private String textAlight;
    private String fontFamily;
    private String fontWeight;
    private String fontSize;
    private String fontColor;
    private String textStyle;
    private String backgroundColor;
    private int timeAppear;

    @ManyToOne
    @JoinColumn(name = "lecture_video_id")
    private LectureVideo lectureVideo;

    private Long lecVidQuesId;

    @ManyToOne
    @JoinColumn(name = "lecture_slide_id")
    private LectureSlide lectureSlide;


}

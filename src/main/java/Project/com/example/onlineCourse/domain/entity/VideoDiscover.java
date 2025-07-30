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
@Table(name = "video_discovers")
public class VideoDiscover {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;
  String text;
  String attachImage;
  String fileName;
  String fileType;
  String downloadUrl;
  String textAlight;
  String fontFamily;
  String fontWeight;
  String fontSize;
  String fontColor;
  String textStyle;
  String backgroundColor;
  int timeAppear;

  @ManyToOne
  @JoinColumn(name = "lecture_video_id")
  LectureVideo lectureVideo;

  @ManyToOne
  @JoinColumn(name = "lecture_slide_id")
  LectureSlide lectureSlide;


}

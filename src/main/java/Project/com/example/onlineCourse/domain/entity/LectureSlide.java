package Project.com.example.onlineCourse.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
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
@Table(name = "lecture_slides")
public class LectureSlide {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;
  String name;

  String layout;
  String backgroundColor;

  String backgroundImage;

  String thumbnailSlide;
  String fileNameBG;
  String fileTypeBG;
  String downloadUrlBG;
  String fileNameThumb;
  String fileTypeThumb;
  String downloadUrlThumb;

  //  String status;

  @ManyToOne
  @JoinColumn(name = "section_id")
  Section section;

  @OneToMany(mappedBy = "lectureSlide", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<VideoQuestionFast> videoQuestionFast;

  @OneToMany(mappedBy = "lectureSlide", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<VideoQuestionSituation1> videoQuestionSituation1s;

  @OneToMany(mappedBy = "lectureSlide", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<VideoDiscover> videoDiscovers;

  @OneToMany(mappedBy = "lectureSlide", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<LectureVideo> lectureVideos;

  @OneToMany(mappedBy = "lectureSlide", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<VideoVoice> videoVoices;
}

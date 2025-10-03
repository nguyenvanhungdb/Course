package Project.com.example.onlineCourse.domain.entity;

import Project.com.example.onlineCourse.domain.enums.VideoStatus;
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
@Table(name = "lecture_videos")
public class LectureVideo {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;
  String name;
  String description;
  String thumbnailUrl;
  String fileName;
  String fileType;
  String downloadUrl;
  int position;
  int duration;

  @Enumerated(EnumType.ORDINAL)
  VideoStatus status;


  @ManyToOne
  @JoinColumn(name = "section_id")
  Section section;

  @OneToMany(mappedBy = "lectureVideo", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<VideoQuestionSituation> videoQuestionSituationList;

  @OneToMany(mappedBy = "lectureVideo", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<VideoDiscover> videoDiscovers;

  @ManyToOne
  @JoinColumn(name = "lecture_question_id")
  LectureQuestion lectureQuestion;

  @ManyToOne
  @JoinColumn(name = "lecture_slide_id")
  LectureSlide lectureSlide;

  @OneToMany(mappedBy = "lectureVideo", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<VideoVoice> videoVoices;

  @OneToMany(mappedBy = "lectureVideo", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<VideoSegment> videoSegments;

  @OneToMany(mappedBy = "lectureVideo", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<VideoQuestionFast> videoQuestionFasts;
}

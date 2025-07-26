package Project.com.example.onlineCourse.domain.entity;

import Project.com.example.onlineCourse.domain.enums.SectionType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(name = "sections")
public class Section {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;
  String name;

  @Enumerated(EnumType.ORDINAL)
  SectionType type;

  int position;

  @JsonIgnore
  @OneToMany(mappedBy = "section")
  List<LectureVideo> lectureVideos;

  @ManyToOne
  @JsonIgnore
  @JoinColumn(name = "course_id")
  Course course;

  @OneToMany(mappedBy = "section", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<LectureQuestion> lectureQuestions;

  @OneToMany(mappedBy = "section", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<LectureSlide> lectureSlides;

  @OneToMany(mappedBy = "section", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<SectionProgress> sectionProgresses;

  @OneToMany(mappedBy = "section", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<CourseNote> courseNotes;
}

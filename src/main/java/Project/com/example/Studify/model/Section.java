package Project.com.example.Studify.model;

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
    private Long id;
    private String name;;
    private String type;
    private int position;

    @OneToMany(mappedBy = "section")
    private List<LectureVideo> lectureVideos;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    @OneToMany(mappedBy = "section")
    private List<LectureQuestion> lectureQuestions;

    @OneToMany(mappedBy = "section")
    private List<LectureSlide> lectureSlides;

    @OneToMany(mappedBy = "section")
    private List<SectionProgress> sectionProgresses;

    @OneToMany(mappedBy = "section")
    private List<CourseNote> courseNotes;
}

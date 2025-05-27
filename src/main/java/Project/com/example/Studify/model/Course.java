package Project.com.example.Studify.model;

import Project.com.example.Studify.enums.Boolean;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Blob;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "courses")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private String courseType;
    private Duration duration;
    private int copyright;
    private Boolean isSequential;
    private int sortIndex;
    private Boolean published;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long createdBy;
    private Long updatedBy;
    private int totalRating;
    private int totalRating5;
    private int totalRating4;
    private int totalRating3;
    private int totalRating2;
    private int totalRating1;
    private Double averageRating;
    private Long totalLearners;
    private int totalSection;
    private int countFelling1;
    private int countFelling2;
    private int countFelling3;
    private int countFelling4;

    @Lob
    private Blob thumbnail;
    private Double rating;

    @OneToOne(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
    private Certificate certificate;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @OneToMany(mappedBy = "course")
    private List<Section> sections;

    @ManyToMany(mappedBy = "courses")
    private List<Author> authors;

    @ManyToOne
    @JoinColumn(name = "user_course_follow_id")
    private UserCourseFollow userCourseFollows;

    @OneToMany(mappedBy = "course")
    private List<Comment> comments;

    @ManyToOne
    @JoinColumn(name = "course_follow_id")
    private CourseFollow courseFollow;

    @OneToOne(mappedBy = "course")
    private SectionProgress sectionProgress;

    @ManyToOne
    @JoinColumn(name = "courses")
    private CourseTag courseTag;

    @OneToMany(mappedBy = "course")
    private List<CourseFaq> courseFaqs;

    @OneToMany(mappedBy = "course")
    private List<CourseRating> courseRatings;

    @OneToMany(mappedBy = "course")
    private List<CourseNote> courseNotes;

    @ManyToOne
    @JoinColumn(name = "userCourse_id")
    private UserCourse userCourse;

    @OneToMany(mappedBy = "lastViewCourse")
    private List<User> userLastViewCourses;

    private Long topicId;
    private Long packageId;
}

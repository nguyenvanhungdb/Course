package Project.com.example.onlineCourse.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.sql.Blob;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "courses")
public class Course {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;
  String name;
  String description;
  int duration;
  String copyright;
  int isSequential;
  int sortIndex;
  int published;
  int active;
  LocalDateTime createdAt;
  LocalDateTime updatedAt;
  Long createdBy;
  Long updatedBy;
  int totalRating;
  int totalRating5;
  int totalRating4;
  int totalRating3;
  int totalRating2;
  int totalRating1;
  Double averageRating;
  Long totalLearners;
  int totalSection;
  int countFelling1;
  int countFelling2;
  int countFelling3;
  int countFelling4;

  @Lob
  Blob thumbnail;
  Double rating;

  @OneToOne(mappedBy = "course", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
  Certificate certificate;

  @OneToOne(mappedBy = "course", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
  CourseType courseType;

  @OneToOne(mappedBy = "course", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
  CourseLevel courseLevel;

  @OneToOne(mappedBy = "course", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
  Topic topic;

  @ManyToOne
  @JoinColumn(name = "user_id")
  User user;

  @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<Section> sections;

  @ManyToMany(mappedBy = "courses", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  List<Author> authors;

  @ManyToOne
  @JoinColumn(name = "user_course_follow_id")
  UserCourseFollow userCourseFollows;

  @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<Comment> comments;

  @ManyToOne
  @JoinColumn(name = "course_follow_id")
  CourseFollow courseFollow;

  @OneToOne(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  SectionProgress sectionProgress;

  @ManyToMany
  @JoinTable(
      name = "course_tags",
      joinColumns = @JoinColumn(name = "course_id"),
      inverseJoinColumns = @JoinColumn(name = "tag_id")
  )
  List<Tag> tags;

//    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<CourseTag> courseTags;

  @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<CourseFaq> courseFaqs;

  @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<CourseRating> courseRatings;

  @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<CourseNote> courseNotes;

  @ManyToOne
  @JoinColumn(name = "userCourse_id")
  UserCourse userCourse;

  @OneToMany(mappedBy = "lastViewCourse")
  List<User> userLastViewCourses;

  @OneToOne
  @JoinColumn(name = "package_id")
  Package aPackage;
}

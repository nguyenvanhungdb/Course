package Project.com.example.onlineCourse.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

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
  Long totalLearners;
  int totalSection;
  String thumbnail;

  @OneToOne(mappedBy = "course", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
  Certificate certificate;

  @ManyToOne()
  @JoinColumn(name = "course_type_id")
  CourseType courseType;

  @ManyToOne()
  @JoinColumn(name = "course_level_id")
  CourseLevel courseLevel;

  @ManyToOne()
  @JoinColumn(name = "topic_id")
  Topic topic;

  @ManyToOne
  @JoinColumn(name = "user_id")
  User user;

  @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<Section> sections;

  @JsonIgnore
  @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
  List<CoursesAuthors> coursesAuthors;

  @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<CoursesTags> coursesTags;


  @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<Comment> comments;

  @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<CourseFollow> courseFollows;

  @JsonIgnore
  @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<CourseFaq> courseFaqs;

  @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<UserCourse> userCourses;

  @OneToMany(mappedBy = "lastViewCourse")
  List<User> userLastViewCourses;

  @OneToOne
  @JoinColumn(name = "package_id")
  CoursePackage aPackage;

  @OneToOne(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  CourseRating courseRating;

  @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<CourseFeedback> courseFeedbacks;
}

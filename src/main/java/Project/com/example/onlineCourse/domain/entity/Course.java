package Project.com.example.onlineCourse.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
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

  @JsonIgnore
  @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
  List<CoursesAuthors> coursesAuthors;

  @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<CoursesTags> coursesTags;

  @ManyToOne
  @JoinColumn(name = "user_course_follow_id")
  UserCourseFollow userCourseFollows;

  @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<Comment> comments;

  @ManyToOne
  @JoinColumn(name = "course_follow_id")
  CourseFollow courseFollow;

  @JsonIgnore
  @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<CourseFaq> courseFaqs;

//  @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
//  List<UserRatingCourse> userRatingCourses;

//  @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
//  List<CourseNote> courseNotes;

  @ManyToOne
  @JoinColumn(name = "userCourse_id")
  UserCourse userCourse;

  @OneToMany(mappedBy = "lastViewCourse")
  List<User> userLastViewCourses;

  @OneToOne
  @JoinColumn(name = "package_id")
  Package aPackage;

  @OneToOne(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  CourseRating courseRating;

  @OneToOne(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  CourseFeedback courseFeedback;
}

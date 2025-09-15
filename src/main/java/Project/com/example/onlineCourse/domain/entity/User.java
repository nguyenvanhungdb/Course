package Project.com.example.onlineCourse.domain.entity;

import Project.com.example.onlineCourse.domain.enums.AccountStatus;
import Project.com.example.onlineCourse.domain.enums.GenderStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users")
public class User {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;
  String name;
  String email;
  String password;
  LocalDate birthDate;
  String address;
  String phoneNumber;
  GenderStatus gender;
  String introduce;
  String profileImage;
  String thumbnailImage;
  String job;
  LocalDateTime vipUpdatedAt;
  LocalDateTime vipEndAt;
  LocalDateTime learnerOnboardAt;
  LocalDateTime creatorOnboardEndAt;
  LocalDateTime createdAt;
  LocalDateTime updatedAt;
  AccountStatus status;
  LocalDateTime bannedAt;
  String bannedReason;
  BigDecimal balance;

  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  List<RefreshToken> refreshToken;

  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  List<Course> courses;

  @ManyToOne
  @JoinColumn(name = "district_id")
  District district;

  @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  Author author;

  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  List<BugReport> bugReports;

  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  List<NotifyCourse> notifyCourses;

  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  List<PaymentRequest> paymentRequests;

  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  List<Transaction> transactions;

  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  List<Certificate> certificates;

  @ManyToOne
  @JoinColumn(name = "user_id")
  UserCourseFollow userCourseFollows;

  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<Comment> comments;

  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<CommentReaction> commentReactions;

  @OneToMany(mappedBy = "sender", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  List<NotifyComment> notifyCommentsSent;

  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  List<NotiComUser> notiComUsers;

  @ManyToOne
  @JoinColumn(name = "course_follow_id")
  CourseFollow courseFollow;

  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  List<UserMessage> userMessages;

  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  List<GroupUser> groupUsers;

  @OneToMany(mappedBy = "userReportedId", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  List<Report> reports;

  @OneToOne(mappedBy = "targetId", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  Report report;

//  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//  List<UserRatingCourse> userRatingCourses;

  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<CourseNote> courseNote;

  @ManyToOne
  @JoinColumn(name = "user_course_id")
  UserCourse userCourse;

  @ManyToOne
  @JoinColumn(name = "province_id")
  Province province;

  @ManyToOne
  @JoinColumn(name = "lastViewCourse_id")
  Course lastViewCourse;

  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  List<UserPackage> userPackages;

  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  List<Order> orders;

  @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  UserTotalCourse userTotalCourse;

  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  List<UserRole> role;
}

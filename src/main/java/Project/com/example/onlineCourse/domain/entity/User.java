package Project.com.example.onlineCourse.domain.entity;

import Project.com.example.onlineCourse.domain.enums.AccountStatus;
import Project.com.example.onlineCourse.domain.enums.GenderStatus;
import Project.com.example.onlineCourse.domain.enums.RoleStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.sql.Blob;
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

     @ElementCollection(fetch = FetchType.EAGER)
     @Enumerated(EnumType.ORDINAL)
     List<RoleStatus> roles;

     LocalDate birthDate;
     String address;
     String phoneNumber;
     GenderStatus gender;
     String introduce;

    @Lob
     Blob profileImage;

    @Lob
     Blob thumbnailImage;

     String job;
     Long totalFollowers;
     LocalDateTime vipUpdatedAt;
     LocalDateTime vipEndAt;
     int totalMediaSizeUploaded;
     LocalDateTime learnerOnboardAt;
     LocalDateTime creatorOnboardEndAt;
     int totalCourse;
     int totalCourseBasicLearned;
     int totalCourseProLearned;
     int totalCourseCertLearned;
     int totalCourseCompleted;
     LocalDateTime createdAt;
     LocalDateTime updatedAt;
     LocalDateTime deletedAt;
     AccountStatus status;
     LocalDateTime bannedAt;
     String bannedReason;
     List<RoleStatus> role;
     BigDecimal balance;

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

    @ManyToMany(mappedBy = "receivers", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
     List<NotifyComment> notifyCommentsReceived;

    @ManyToOne
    @JoinColumn(name = "course_follow_id")
     CourseFollow courseFollow;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
     List<SectionProgress> sectionProgresses;

    @ManyToMany
    @JoinTable(
            name = "users_messages",
            joinColumns = @JoinColumn(name = "sender_id"),
            inverseJoinColumns = @JoinColumn( name ="message_id")
    )
     List<Message> messages;

    @ManyToMany(mappedBy = "receiverId", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
     List<Message> messagesReceived;

    @OneToMany(mappedBy = "userReportedId", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
     List<Report> reports;

    @OneToOne(mappedBy = "targetId", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
     Report report;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
     List<CourseRating> courseRating;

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

    @ManyToMany
    @JoinTable(
            name = "user_package",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "package_id")
    )
     List<Package> packages;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
     List<Order> orders;


}

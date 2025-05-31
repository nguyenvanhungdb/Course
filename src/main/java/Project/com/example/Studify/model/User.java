package Project.com.example.Studify.model;

import Project.com.example.Studify.enums.AccountStatus;
import Project.com.example.Studify.enums.GenderStatus;
import Project.com.example.Studify.enums.RoleStatus;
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
    private Long id;
    private String name;
    private String email;
    private String password;
    private List<RoleStatus> roles;
    private LocalDate birthDate;
    private String address;
    private String phoneNumber;
    private GenderStatus gender;
    private String introduce;

    @Lob
    private Blob profileImage;

    @Lob
    private Blob thumbnailImage;

    private String job;
    private Long totalFollowers;
    private LocalDateTime vipUpdatedAt;
    private LocalDateTime vipEndAt;
    private int totalMediaSizeUploaded;
    private LocalDateTime learnerOnboardAt;
    private LocalDateTime creatorOnboardEndAt;
    private int totalCourse;
    private int totalCourseBasicLearned;
    private int totalCourseProLearned;
    private int totalCourseCertLearned;
    private int totalCourseCompleted;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;
    private AccountStatus status;
    private LocalDateTime bannedAt;
    private String bannedReason;
    private List<RoleStatus> role;
    private BigDecimal balance;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Course> courses;

    @ManyToOne
    @JoinColumn(name = "district_id")
    private District district;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Author author;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<BugReport> bugReports;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<NotifyCourse> notifyCourses;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<PaymentRequest> paymentRequests;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Transaction> transactions;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Certificate> certificates;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserCourseFollow userCourseFollows;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Comment> comments;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<CommentReaction> commentReactions;

    @OneToMany(mappedBy = "sender", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<NotifyComment> notifyCommentsSent;

    @ManyToMany(mappedBy = "receivers", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<NotifyComment> notifyCommentsReceived;

    @ManyToOne
    @JoinColumn(name = "course_follow_id")
    private CourseFollow courseFollow;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<SectionProgress> sectionProgresses;

    @ManyToMany
    @JoinTable(
            name = "users_messages",
            joinColumns = @JoinColumn(name = "sender_id"),
            inverseJoinColumns = @JoinColumn( name ="message_id")
    )
    private List<Message> messages;

    @ManyToMany(mappedBy = "receiverId", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Message> messagesReceived;

    @OneToMany(mappedBy = "userReportedId", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Report> reports;

    @OneToOne(mappedBy = "targetId", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Report report;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<CourseRating> courseRating;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<CourseNote> courseNote;

    @ManyToOne
    @JoinColumn(name = "user_course_id")
    private UserCourse userCourse;

    @ManyToOne
    @JoinColumn(name = "province_id")
    private Province province;

    @ManyToOne
    @JoinColumn(name = "lastViewCourse_id")
    private Course lastViewCourse;

    @ManyToMany
    @JoinTable(
            name = "user_package",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "package_id")
    )
    private List<Package> packages;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Order> orders;


}

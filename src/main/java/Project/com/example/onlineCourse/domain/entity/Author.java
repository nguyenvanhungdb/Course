package Project.com.example.onlineCourse.domain.entity;

import Project.com.example.onlineCourse.domain.enums.AuthorStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "authors")
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     Long id;
     String name;
     int totalCourse;
     String introduce;
     LocalDateTime createdAt;
     LocalDateTime updatedAt;
     Long createdBy;
     Long updatedBy;
     AuthorStatus status;

    @OneToOne
    @JoinColumn(name = "user_id")
     User user;

    @ManyToMany
    @JoinTable(
            name = "authors_courses",
            joinColumns = @JoinColumn(name = "author_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id")
    )
     List<Course> courses;

    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
     List<Certificate> certificates;

    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
     List<NotifyCourse> notifyCourses;

    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
     List<CourseFaq> courseFaqs;


}

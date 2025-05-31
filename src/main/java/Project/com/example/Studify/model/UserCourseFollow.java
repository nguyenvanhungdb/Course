package Project.com.example.Studify.model;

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
@Table(name = "user_course_follows")
public class UserCourseFollow {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

//    private Long userId;
//    private Long courseId;

    @OneToMany(mappedBy = "userCourseFollows", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Course> courses;

    @OneToMany(mappedBy = "userCourseFollows", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<User> user;

    private LocalDateTime followAt;
}

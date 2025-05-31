package Project.com.example.onlineCourse.domain.entity;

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
     Long id;

//     Long userId;
//     Long courseId;

    @OneToMany(mappedBy = "userCourseFollows", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
     List<Course> courses;

    @OneToMany(mappedBy = "userCourseFollows", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
     List<User> user;

     LocalDateTime followAt;
}

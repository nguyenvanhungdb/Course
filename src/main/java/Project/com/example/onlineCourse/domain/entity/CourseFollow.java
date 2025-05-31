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
@Table(name = "course_follows")
public class CourseFollow {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     Long id;

    @OneToMany(mappedBy = "courseFollow", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
     List<User> users;

    @OneToMany(mappedBy = "courseFollow",cascade = CascadeType.ALL, fetch = FetchType.LAZY)
     List<Course> courses;

     LocalDateTime createdAt;
}

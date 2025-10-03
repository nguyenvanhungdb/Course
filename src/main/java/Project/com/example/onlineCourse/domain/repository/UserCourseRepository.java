package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.UserCourse;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserCourseRepository extends JpaRepository<UserCourse, Long> {
}

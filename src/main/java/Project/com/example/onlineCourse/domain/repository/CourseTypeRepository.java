package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.CourseType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseTypeRepository extends JpaRepository<CourseType, Long> {
}

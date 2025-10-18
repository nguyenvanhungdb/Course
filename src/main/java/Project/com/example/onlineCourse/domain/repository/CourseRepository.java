package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.Certificate;
import Project.com.example.onlineCourse.domain.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {
  List<Course> findByNameContainingIgnoreCase(String name);

  void deleteByCertificate(Certificate certificate);
}

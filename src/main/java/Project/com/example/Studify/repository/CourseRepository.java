package Project.com.example.Studify.repository;

import Project.com.example.Studify.model.Course;
import Project.com.example.Studify.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByUser(User user);

    List<Course> findByNameContainingIgnoreCase(String name);
    List<Course> findByIdOrNameContainingIgnoreCase(Long id, String name);

    List<Course> findByDescriptionContainingIgnoreCase(String description);

    List<Course> findByCourseTypeContainingIgnoreCase(String courseType);

    List<Course> findByAverageRatingBetween(Double averageRating,double maxRating);

    List<Course> findByAuthors_Id(Long id);

    List<Course> findByAuthors_Name(String name);
}

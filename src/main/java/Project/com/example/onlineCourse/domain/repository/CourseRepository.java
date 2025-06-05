package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findByNameContainingIgnoreCase(String name);
    List<Course> findByIdOrNameContainingIgnoreCase(Long id, String name);

    List<Course> findByDescriptionContainingIgnoreCase(String description);

    List<Course> findByCourseTypeContainingIgnoreCase(String courseType);

    List<Course> findByAverageRatingBetween(Double averageRating,double maxRating);

    List<Course> findByAuthors_Id(Long id);

    List<Course> findByAuthors_Name(String name);

    List<Course> findByTags_Name(String name);


//    List<Course> findCourseByAuthorsIdOrNameContainingIgnoreCase(Long id, String name);


}

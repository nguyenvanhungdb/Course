package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.Course;
import Project.com.example.onlineCourse.domain.entity.CoursesAuthors;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CoursesAuthorsRepository extends JpaRepository<CoursesAuthors, Long> {
  @Query("select ac.course from CoursesAuthors ac where ac.author.name like %:authorName% ")
  List<Course> findCoursesByAuthorName(@Param("authorName") String authorName);

  @Query("SELECT ac.course FROM CoursesAuthors ac where ac.author.id = :authorId")
  List<Course> findCoursesByAuthorId(@Param("authorId") Long authorId);
}

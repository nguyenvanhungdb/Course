package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.Course;
import Project.com.example.onlineCourse.domain.entity.CoursesTags;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CoursesTagsRepository extends JpaRepository<CoursesTags, Long> {
  @Query("SELECT ct from CoursesTags ct where ct.tag.id = :tagId")
  List<Course> findCoursesByTagId(@Param("tagId") Long tagId);

}

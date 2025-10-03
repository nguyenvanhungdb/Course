package Project.com.example.onlineCourse.domain.utils.mapper.helper.topic;

import Project.com.example.onlineCourse.domain.entity.Course;
import org.mapstruct.Named;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TopicMapperHelper {

  @Named("mapCoursesToIds")
  List<Long> mapCoursesToIds(List<Course> courses) {
    if (courses == null) return null;
    return courses.stream().map(Course::getId).toList();
  }

  @Named("mapCourseIdsToCourses")
  List<Course> mapCourseIdsToCourses(List<Long> courseIds) {
    if (courseIds == null) return null;
    return courseIds.stream().map(id -> {
      Course course = new Course();
      course.setId(id);
      return course;
    }).toList();
  }
}

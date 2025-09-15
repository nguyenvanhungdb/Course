package Project.com.example.onlineCourse.domain.utils.mapper.helper.author;

import Project.com.example.onlineCourse.domain.entity.Course;
import Project.com.example.onlineCourse.domain.entity.CoursesAuthors;
import org.mapstruct.Named;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class AuthorMapperHelper {

  @Named("mapCoursesAuthorsToCourseIds")
  public List<Long> mapCoursesAuthorsToCourseIds(List<CoursesAuthors> coursesAuthors) {
    if (coursesAuthors == null) return null;
    return coursesAuthors.stream()
            .map(ca -> ca.getCourse().getId())
            .collect(Collectors.toList());
  }

  @Named("mapCourseIdsToCoursesAuthors")
  public List<CoursesAuthors> mapCourseIdsToCoursesAuthors(List<Long> courseIds) {
    if (courseIds == null) return null;
    return courseIds.stream()
            .map(courseId -> {
              CoursesAuthors ca = new CoursesAuthors();
              Course course = new Course();
              course.setId(courseId);
              ca.setCourse(course);
              return ca;
            }).collect(Collectors.toList());
  }
}

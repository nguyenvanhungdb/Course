package Project.com.example.onlineCourse.domain.utils.mapper.helper.course;

import Project.com.example.onlineCourse.application.dto.response.CourseResponse;
import Project.com.example.onlineCourse.application.dto.request.course.CourseRequest;
import Project.com.example.onlineCourse.domain.entity.Course;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {CourseMapperHelper.class})
public interface CourseMapper {
  Course toCourse(CourseRequest courseRequest);

  CourseResponse toCourseResponse(Course course);
}
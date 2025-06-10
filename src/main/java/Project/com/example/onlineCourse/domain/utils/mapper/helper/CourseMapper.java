package Project.com.example.onlineCourse.domain.utils.mapper.helper;

import Project.com.example.onlineCourse.application.dto.response.CourseResponse;
import Project.com.example.onlineCourse.application.dto.request.course.CourseRequest;
import Project.com.example.onlineCourse.domain.entity.Course;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.course.CourseMapperHelper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses={CourseMapperHelper.class})
public interface CourseMapper {
  Course toCourse(CourseRequest courseRequest);
  CourseResponse toCourseResponse(Course course);
}
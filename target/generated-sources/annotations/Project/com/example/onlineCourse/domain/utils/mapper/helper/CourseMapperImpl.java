package Project.com.example.onlineCourse.domain.utils.mapper.helper;

import Project.com.example.onlineCourse.application.dto.request.course.CourseRequest;
import Project.com.example.onlineCourse.application.dto.response.CourseResponse;
import Project.com.example.onlineCourse.domain.entity.Course;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-06-10T22:24:56+0700",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 23.0.2 (Homebrew)"
)
@Component
public class CourseMapperImpl implements CourseMapper {

    @Override
    public Course toCourse(CourseRequest courseRequest) {
        if ( courseRequest == null ) {
            return null;
        }

        Course course = new Course();

        course.setName( courseRequest.getName() );
        course.setDescription( courseRequest.getDescription() );
        course.setDuration( courseRequest.getDuration() );
        course.setIsSequential( courseRequest.getIsSequential() );
        course.setAverageRating( (double) courseRequest.getAverageRating() );
        course.setThumbnail( courseRequest.getThumbnail() );

        return course;
    }

    @Override
    public CourseResponse toCourseResponse(Course course) {
        if ( course == null ) {
            return null;
        }

        CourseResponse courseResponse = new CourseResponse();

        return courseResponse;
    }
}

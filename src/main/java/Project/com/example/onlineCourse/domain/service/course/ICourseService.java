package Project.com.example.onlineCourse.domain.service.course;

import Project.com.example.onlineCourse.application.dto.request.course.CourseRequest;
import Project.com.example.onlineCourse.domain.entity.Course;

import java.util.List;

public interface ICourseService {
    Course create(CourseRequest request);

    void deleteById(Long id);

    Course updateById(Long id, CourseRequest req);

    List<Course> getAllCourse();

//    List<Course> getByUserId(Long id);
//    List<Course> getByUsername(String name);

    Course getByCourseId(Long id);
    List<Course> getCourseByCourseName(String name);
    List<Course> getByIdOrName(Long id, String name);
    List<Course> getCourseByCourseDescription(String description);
    List<Course> getCourseByCourseType(String courseType);

//    List<Course> getCourseByCopyright(String copyright);
    List<Course> getCourseByCourseRating(Double averageRating);

    List<Course> getCourseByAuthorId(Long id);
    List<Course> getCourseByAuthorName(String name);
    List<Course> findCourseByAuthorsIdOrNameContainingIgnoreCase(Long id, String name);

//    Course getCourseByTagId(Long id);
    List<Course> getCourseByTagName(String name);
    List<Course> getCourseByTagIdAndTagName(Long id, String name);

    List<Course> getCourseByPackageName(String name);
    Course getCourseByPackageId(Long id);
    List<Course> getCourseByPackageNameAndPackageId(String name, String id);

    List<Course> getCourseByTime(Long createdAt);
}

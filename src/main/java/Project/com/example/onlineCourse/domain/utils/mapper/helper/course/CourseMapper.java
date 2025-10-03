package Project.com.example.onlineCourse.domain.utils.mapper.helper.course;

import Project.com.example.onlineCourse.application.dto.request.course.CourseRequest;
import Project.com.example.onlineCourse.application.dto.response.CourseResponse;
import Project.com.example.onlineCourse.domain.entity.Course;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = CourseMapperHelper.class)
public interface CourseMapper {
  Course toCourse(CourseRequest courseRequest);


  //  @Mapping(source = "certificate.id", target = "certificateId")
//  @Mapping(source = "topic.id", target = "topicId")
//  @Mapping(source = "user.id", target = "userId")
//  @Mapping(source = "section.id", target = "sectionId", qualifiedByName = "mapSectionIds")
//  @Mapping(source = "courseType.id", target = "courseTypeId")
//  @Mapping(source = "courseLevel.id", target = "courseLevelId")
//  @Mapping(source = "courseFollow.id", target = "courseFollowId")
//  @Mapping(source = "courseFag.id", target = "courseFagId")
//  @Mapping(source = "userRatingCourse.id", target = "userRatingCourseId")
//  @Mapping(source = "courseNote.id", target = "courseNoteId")
//  @Mapping(source = "courseRating.id", target = "courseRatingId")
//  @Mapping(source = "courseFeeling.id", target = "courseFeelingId")
//  @Mapping(source = "courseAuthor.id", target = "courseAuthorId")
//  @Mapping(source = "coursesTags", target = "courseTagId", qualifiedByName = "mapTagIds")
//  @Mapping(source = "userCourseFollow.id", target = "userCourseFollowId")
//  @Mapping(source = "package.id", target = "packageId")
  @Mapping(source = "userCourses", target = "userId", qualifiedByName = "mapUserIds")
  CourseResponse toCourseResponse(Course course);


  void updateCourseFromRequest(CourseRequest courseRequest, @MappingTarget Course course);

  List<CourseResponse> toCourseResponseList(List<Course> courseList);
}

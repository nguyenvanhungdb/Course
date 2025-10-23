package Project.com.example.onlineCourse.domain.utils.mapper.helper.course_feedback;

import Project.com.example.onlineCourse.application.dto.request.course_feedback.CourseFeedbackRequest;
import Project.com.example.onlineCourse.application.dto.response.CourseFeedbackResponse;
import Project.com.example.onlineCourse.domain.entity.CourseFeedback;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = CourseFeedbackMapperHelper.class)
public interface CourseFeedbackMapper {

  @Mapping(source = "courseId", target = "course.id")
  @Mapping(source = "userId", target = "user.id")
  CourseFeedback toCourseFeedback(CourseFeedbackRequest request);

  @Mapping(source = "course.id", target = "courseId")
  @Mapping(source = "user.id", target = "userId")
  CourseFeedbackResponse toCourseFeedbackResponse(CourseFeedback courseFeedback);

  List<CourseFeedbackResponse> toCourseFeedbackResponses(List<CourseFeedback> courseFeedbacks);
}

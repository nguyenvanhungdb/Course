package Project.com.example.onlineCourse.domain.utils.mapper.helper.topic;

import Project.com.example.onlineCourse.application.dto.request.topic.TopicRequest;
import Project.com.example.onlineCourse.application.dto.response.TopicResponse;
import Project.com.example.onlineCourse.domain.entity.Topic;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = TopicMapperHelper.class)
public interface TopicMapper {

  @Mapping(source = "course", target = "courseIds", qualifiedByName = "mapCoursesToIds")
  TopicResponse toTopicResponse(Topic topic);

  @Mapping(source = "courseIds", target = "course", qualifiedByName = "mapCourseIdsToCourses")
  Topic toTopic(TopicRequest request);

  void updateTopicFromRequest(TopicRequest request, @MappingTarget Topic topic);
}

package Project.com.example.onlineCourse.domain.utils.mapper.helper.topic;

import Project.com.example.onlineCourse.application.dto.request.topic.TopicRequest;
import Project.com.example.onlineCourse.application.dto.response.TopicResponse;
import Project.com.example.onlineCourse.domain.entity.Topic;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = TopicMapperHelper.class)
public interface TopicMapper {

  @Mapping(source = "course.id", target = "courseId")
  TopicResponse toTopicResponse(Topic topic);

  @Mapping(source = "courseId", target = "course.id")
  Topic toTopic(TopicRequest request);

  void updateTopicFromRequest(TopicRequest request, @MappingTarget Topic topic);
}

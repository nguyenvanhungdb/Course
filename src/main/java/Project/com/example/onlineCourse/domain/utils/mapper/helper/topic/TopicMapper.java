package Project.com.example.onlineCourse.domain.utils.mapper.helper.topic;

import Project.com.example.onlineCourse.application.dto.request.topic.TopicRequest;
import Project.com.example.onlineCourse.application.dto.response.TopicResponse;
import Project.com.example.onlineCourse.domain.entity.Topic;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = TopicMapperHelper.class)
public interface TopicMapper {
  Topic toTopic(TopicRequest topicRequest);

  TopicResponse toTopicResponse(Topic topic);
}

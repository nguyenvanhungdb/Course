package Project.com.example.onlineCourse.domain.service.topic;

import Project.com.example.onlineCourse.application.dto.request.topic.TopicRequest;
import Project.com.example.onlineCourse.application.dto.response.TopicResponse;

public interface ITopicService {
  TopicResponse getTopicById(Long id);

  TopicResponse createTopic(TopicRequest request);

  TopicResponse updateTopic(Long id, TopicRequest request);

  void deleteTopic(Long id);
}

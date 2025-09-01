package Project.com.example.onlineCourse.domain.service.topic;


import Project.com.example.onlineCourse.application.dto.request.topic.TopicRequest;
import Project.com.example.onlineCourse.application.dto.response.TopicResponse;
import Project.com.example.onlineCourse.domain.entity.Topic;
import org.springframework.stereotype.Service;

import java.util.List;

public interface ITopicService {
  public List<TopicResponse> getTopics();

  public TopicResponse getTopicById(Long topicId);

  public TopicResponse updateTopic(TopicRequest topic, Long topicId);

  public TopicResponse createTopic(TopicRequest topic);

  public void deleteTopic(Long topicId);
}

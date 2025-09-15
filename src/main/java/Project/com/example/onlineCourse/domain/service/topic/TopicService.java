package Project.com.example.onlineCourse.domain.service.topic;

import Project.com.example.onlineCourse.application.dto.request.topic.TopicRequest;
import Project.com.example.onlineCourse.application.dto.response.TopicResponse;
import Project.com.example.onlineCourse.domain.entity.Course;
import Project.com.example.onlineCourse.domain.entity.Topic;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.TopicRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.topic.TopicMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TopicService implements ITopicService {
  private final TopicRepository topicRepository;
  private final TopicMapper topicMapper;

  @Override
  public TopicResponse getTopicById(Long id) {
    Topic topic = topicRepository.findById(id).orElseThrow(() -> new NotFoundException("Topic not found"));
    return topicMapper.toTopicResponse(topic);
  }

  @Transactional
  @Override
  public TopicResponse createTopic(TopicRequest request) {
    Topic topic = topicMapper.toTopic(request);
    return topicMapper.toTopicResponse(topicRepository.save(topic));
  }

  @Override
  public TopicResponse updateTopic(Long id, TopicRequest request) {
    Topic topic = topicRepository.findById(id).orElseThrow(() -> new NotFoundException("Topic not found"));
    topicMapper.updateTopicFromRequest(request, topic);
    return topicMapper.toTopicResponse(topicRepository.save(topic));
  }

  @Transactional
  @Override
  public void deleteTopic(Long id) {
    Topic topic = topicRepository.findById(id).orElseThrow(() -> new NotFoundException("Topic not found"));
    Course course = topic.getCourse();
    if (course != null) {
      course.setTopic(null);
    }
    topicRepository.delete(topic);
  }
}

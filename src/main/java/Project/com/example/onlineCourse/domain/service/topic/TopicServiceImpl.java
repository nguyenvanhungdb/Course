package Project.com.example.onlineCourse.domain.service.topic;

import Project.com.example.onlineCourse.application.dto.request.topic.TopicRequest;
import Project.com.example.onlineCourse.application.dto.response.TopicResponse;
import Project.com.example.onlineCourse.domain.entity.Topic;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.TopicRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.topic.TopicMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TopicServiceImpl implements ITopicService {
  private final TopicRepository topicRepository;
  private final TopicMapper topicMapper;

  @Override
  public List<TopicResponse> getTopics() {
    return topicRepository.findAll().stream().map(topicName -> topicMapper.toTopicResponse(topicName)).collect(Collectors.toList());
  }

  @Override
  public TopicResponse getTopicById(Long topicId) {
    Topic topic = topicRepository.findById(topicId).orElseThrow(() -> new NotFoundException("Topic not found"));
    return topicMapper.toTopicResponse(topic);
  }

  @Override
  public TopicResponse updateTopic(TopicRequest topicReq, Long topicId) {
    Topic existingTopic = topicRepository.findById(topicId).orElseThrow(() -> new NotFoundException("Topic not found"));
    existingTopic.setName(topicReq.getName());
    return topicMapper.toTopicResponse(topicRepository.save(existingTopic));
  }

  @Override
  public TopicResponse createTopic(TopicRequest topicReq) {
    Topic topic = topicRepository.save(topicMapper.toTopic(topicReq));
    return topicMapper.toTopicResponse(topic);
  }

  @Override
  public void deleteTopic(Long topicId) {
    topicRepository.findById(topicId).orElseThrow(() -> new NotFoundException("Topic not found"));
    topicRepository.deleteById(topicId);
  }
}

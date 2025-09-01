package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.topic.TopicRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.TopicResponse;
import Project.com.example.onlineCourse.domain.entity.Topic;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.repository.TopicRepository;
import Project.com.example.onlineCourse.domain.service.topic.ITopicService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/topics")
public class TopicController {
  private final ITopicService topicService;
  private final ResponseFactory responseFactory;

  @GetMapping("")
  public ResponseEntity<ApiResponse<Object>> getAllTopics() {
    List<TopicResponse> topicResponse = topicService.getTopics();
    return responseFactory.successResponseFactory(topicResponse, "Get all topics success", HttpStatus.OK.value());
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getTopicById(@NotNull @PathVariable Long id) {
    TopicResponse topic = topicService.getTopicById(id);
    return responseFactory.successResponseFactory(topic, "Get topic success", HttpStatus.OK.value());
  }

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createTopic(@Valid @RequestBody TopicRequest topicReq) {
    TopicResponse topic = topicService.createTopic(topicReq);
    return responseFactory.successResponseFactory(topic, "Create topic success", HttpStatus.OK.value());
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateTopic(@Valid @RequestBody TopicRequest topic, @NotNull @PathVariable Long id) {
    TopicResponse newTopic = topicService.updateTopic(topic, id);
    return responseFactory.successResponseFactory(newTopic, "Update topic successfully", HttpStatus.OK.value());
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteTopic(@NotNull @PathVariable Long id) {
    topicService.deleteTopic(id);
    return responseFactory.successResponseFactory(id, "Delete topic success", HttpStatus.OK.value());
  }
}


//public List<Topic> getTopics() {
//  return List.of();
//}
//
//@Override
//public Topic getTopicById(Long topicId) {
//  return null;
//}
//
//@Override
//public Topic updateTopic(Topic topic, Long topicId) {
//  return null;
//}
//
//@Override
//public Topic createTopic(String topicName) {
//  return null;
//}
//
//@Override
//public void deleteTopic(Long topicId) {
//
//}
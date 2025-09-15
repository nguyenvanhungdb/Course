package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.topic.TopicRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.TopicResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import Project.com.example.onlineCourse.domain.service.topic.TopicService;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/topics")
public class TopicController {
  private final TopicService topicService;
  private final ResponseFactory responseFactory;

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getTopicById(@PathVariable Long id) {
    TopicResponse response = topicService.getTopicById(id);
    return responseFactory.successResponseFactory(response, "get topic by id success", 200);
  }

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createTopic(@RequestBody @Valid TopicRequest request) {
    TopicResponse response = topicService.createTopic(request);
    return responseFactory.successResponseFactory(response, "create topic success", 201);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateTopic(@PathVariable Long id, @RequestBody @Valid TopicRequest request) {
    TopicResponse response = topicService.updateTopic(id, request);
    return responseFactory.successResponseFactory(response, "update topic success", 200);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteTopic(@PathVariable Long id) {
    topicService.deleteTopic(id);
    return responseFactory.successResponseFactory(null, "delete topic success", 200);
  }


}

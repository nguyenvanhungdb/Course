package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.notify.NotifyRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.NotifyResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.notify.NotifyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/notify")
public class NotifyController {
  private final NotifyService notifyService;
  private final ResponseFactory responseFactory;

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createNotify(@RequestBody @Valid NotifyRequest request) {
    NotifyResponse response = notifyService.createNotify(request);
    return responseFactory.successResponseFactory(response, "create notify success", 201);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateNotify(@PathVariable Long id, @RequestBody NotifyRequest request) {
    NotifyResponse response = notifyService.updateNotify(request, id);
    return responseFactory.successResponseFactory(response, "update notify success", 200);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteNotify(@PathVariable Long id) {
    notifyService.deleteNotify(id);
    return responseFactory.successResponseFactory(null, "delete notify success", 200);
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getNotifyById(@PathVariable Long id) {
    NotifyResponse response = notifyService.getNotifyById(id);
    return responseFactory.successResponseFactory(response, "get notify success", 200);
  }
}

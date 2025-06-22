package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.faq.FaqListRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.FaqResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.faq.FaqService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@Slf4j
@RestController
@RequestMapping("${api.prefix}/faqs")
@RequiredArgsConstructor
public class FaqController {
  private static final ObjectMapper objectMapper = new ObjectMapper();
  private final FaqService faqService;
  private final ResponseFactory responseFactory;

  @GetMapping("")
  public ResponseEntity<ApiResponse<Object>> getFaqsByCourseId(@Valid @RequestParam Long courseId) {
    FaqResponse faqs = faqService.getFaqsByCourseId(courseId);
    try {
      log.info("getFaqsByCourseId111: {}", objectMapper.writeValueAsString(faqs));
    } catch (Exception e) {
      log.error("Error serializing faqs: ", e);
    }
    return responseFactory.successResponseFactory(faqs, "get faqs success", HttpStatus.OK.value());
  }

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createFaqs(@Valid @RequestBody FaqListRequest faqRequests, @Valid @RequestParam Long courseId) {
    FaqResponse faqs = faqService.createFaqs(faqRequests, courseId);
    return responseFactory.successResponseFactory(faqs, "create faqs success", HttpStatus.OK.value());
  }

  @PutMapping("/{faqId}/courses/{courseId}")
  public ResponseEntity<ApiResponse<Object>> updateFaqs(
      @Valid @RequestBody FaqListRequest faqRequests,
      @PathVariable Long faqId,
      @PathVariable Long courseId) {
    FaqResponse faqs = faqService.updateFaqs(faqRequests, courseId, faqId);
    return responseFactory.successResponseFactory(faqs, "update faqs success", HttpStatus.OK.value());
  }
}

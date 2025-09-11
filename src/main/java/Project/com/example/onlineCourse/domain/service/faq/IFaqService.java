package Project.com.example.onlineCourse.domain.service.faq;

import Project.com.example.onlineCourse.application.dto.request.faq.FaqListRequest;
import Project.com.example.onlineCourse.application.dto.response.FaqResponse;

public interface IFaqService {
  FaqResponse getFaqsByCourseId(Long courseId);

  FaqResponse createFaqs(FaqListRequest faqRequests, Long courseId);

  FaqResponse updateFaqs(FaqListRequest faqRequests, Long courseId, Long faqId);
}

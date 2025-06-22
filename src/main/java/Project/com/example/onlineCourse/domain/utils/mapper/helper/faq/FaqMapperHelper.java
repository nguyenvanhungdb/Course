package Project.com.example.onlineCourse.domain.utils.mapper.helper.faq;

import Project.com.example.onlineCourse.application.dto.request.faq.FaqRequest;
import Project.com.example.onlineCourse.application.dto.response.FaqResponse;
import Project.com.example.onlineCourse.domain.entity.CourseFaq;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class FaqMapperHelper {
  public CourseFaq toFaq(FaqRequest faqRequest) {
    CourseFaq courseFaq = new CourseFaq();
    courseFaq.setQuestion(faqRequest.getQuestion());
    courseFaq.setAnswer(faqRequest.getAnswer());
    courseFaq.setCreatedAt(LocalDateTime.now());
    courseFaq.setUpdatedAt(LocalDateTime.now());
    return courseFaq;
  }

  public FaqResponse toFaqResponse(List<CourseFaq> courseFaqs) {
    FaqResponse faqResponse = new FaqResponse();
    faqResponse.setFaqs(courseFaqs);
    return faqResponse;
  }
}

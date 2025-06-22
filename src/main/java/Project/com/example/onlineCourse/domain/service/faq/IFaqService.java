package Project.com.example.onlineCourse.domain.service.faq;

import Project.com.example.onlineCourse.application.dto.request.course.CourseRequest;
import Project.com.example.onlineCourse.application.dto.request.faq.FaqListRequest;
import Project.com.example.onlineCourse.application.dto.request.faq.FaqRequest;
import Project.com.example.onlineCourse.application.dto.response.CourseResponse;
import Project.com.example.onlineCourse.application.dto.response.FaqResponse;
import Project.com.example.onlineCourse.domain.entity.CourseFaq;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;

import java.util.List;
import java.util.Set;

public interface IFaqService {
  FaqResponse getFaqsByCourseId(Long courseId);

  FaqResponse createFaqs(FaqListRequest faqRequests, Long courseId);

  FaqResponse updateFaqs(FaqListRequest faqRequests, Long courseId, Long faqId);
}

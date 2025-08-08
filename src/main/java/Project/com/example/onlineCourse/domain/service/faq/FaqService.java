package Project.com.example.onlineCourse.domain.service.faq;

import Project.com.example.onlineCourse.application.dto.request.faq.FaqListRequest;
import Project.com.example.onlineCourse.application.dto.response.FaqResponse;
import Project.com.example.onlineCourse.domain.entity.Course;
import Project.com.example.onlineCourse.domain.entity.CourseFaq;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.CourseRepository;
import Project.com.example.onlineCourse.domain.repository.FaqRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.faq.FaqMapper;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.faq.FaqMapperHelper;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
@Setter
@Getter
@RequiredArgsConstructor
public class FaqService implements IFaqService {
  private final FaqRepository faqRepository;
  private final FaqMapper faqMapper;
  private final FaqMapperHelper faqMapperHelper;
  private final CourseRepository courseRepository;
  private final ObjectMapper objectMapper;

  @Override
  public FaqResponse getFaqsByCourseId(Long courseId) {
    if (courseId == null || !courseRepository.existsById(courseId)) {
      throw new NotFoundException("Course not found");
    }
    return faqMapperHelper.toFaqResponse(faqRepository.findCourseFaqByCourseId(courseId));
  }

  @Override
  @Transactional
  public FaqResponse createFaqs(FaqListRequest faqRequests, Long courseId) {
    if (courseId == null || !courseRepository.existsById(courseId)) {
      throw new NotFoundException("Course not found");
    }
    Course currentCourse = courseRepository.findById(courseId).orElseThrow(() -> new NotFoundException("Course not found"));

    List<CourseFaq> courseFaqs = faqRequests.getFaqs().stream().map(faqRequest -> {
      CourseFaq courseFaq = faqMapper.toFaq(faqRequest);
      courseFaq.setCourse(currentCourse);
      return courseFaq;
    }).collect(Collectors.toList());

    return faqMapperHelper.toFaqResponse(faqRepository.saveAll(courseFaqs));
  }

  private void checkCourseExists(Long courseId) {
    if (courseId == null || !courseRepository.existsById(courseId)) {
      throw new NotFoundException("Course not found");
    }
  }

  private void checkFaqBelongsToCourse(Long faqId, Set<Long> courseFaqIds, Long courseId) {
    if (faqId == null || !faqRepository.existsById(faqId)) {
      throw new NotFoundException("Faq id " + faqId + " not found");
    }
    if (!courseFaqIds.contains(faqId)) {
      throw new NotFoundException("Faq id " + faqId + " does not belong to course id " + courseId);
    }
  }

  @Override
  @Transactional
  public FaqResponse updateFaqs(FaqListRequest faqRequests, Long courseId, Long unusedFaqId) {
    checkCourseExists(courseId);

    List<CourseFaq> courseFaqsExits = faqRepository.findCourseFaqByCourseId(courseId);
    Set<Long> courseFaqIds = courseFaqsExits.stream()
            .map(CourseFaq::getId)
            .collect(Collectors.toSet());
    Course currentCourse = courseRepository.findById(courseId).orElseThrow(() -> new NotFoundException("Course not found"));

    List<CourseFaq> courseFaqs = faqRequests.getFaqs().stream().map(faqReq -> {
      Long faqId = faqReq.getId();

      checkFaqBelongsToCourse(faqId, courseFaqIds, courseId);

      CourseFaq courseFaq = faqMapper.toFaq(faqReq);
      courseFaq.setId(faqId);
      courseFaq.setCourse(currentCourse);
      return courseFaq;
    }).collect(Collectors.toList());

    return faqMapperHelper.toFaqResponse(faqRepository.saveAll(courseFaqs));
  }
}

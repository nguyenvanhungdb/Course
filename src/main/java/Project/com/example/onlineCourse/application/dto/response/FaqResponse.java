package Project.com.example.onlineCourse.application.dto.response;

import Project.com.example.onlineCourse.application.dto.request.faq.FaqListRequest;
import Project.com.example.onlineCourse.domain.entity.CourseFaq;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class FaqResponse {
  List<CourseFaq> faqs;
}

package Project.com.example.onlineCourse.application.dto.request.faq;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FaqListRequest {
  @NotNull
  @Size(min = 1, max = 10, message = "FAQ list must contain at least one FAQ and at most 100 FAQs")
  List<FaqRequest> faqs;
}

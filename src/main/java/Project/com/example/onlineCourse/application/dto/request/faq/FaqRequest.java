package Project.com.example.onlineCourse.application.dto.request.faq;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class FaqRequest {
  @NotBlank
  @NotNull
  @Size(min = 1, max = 255, message = "Question must be between 1 and 255 characters")
  String question;

  @NotBlank
  @NotNull
  @Size(min = 1, max = 255, message = "Answer must be between 1 and 255 characters")
  String answer;

//  @NotBlank
//  @NotNull
//  Long courseId;

  Long id;
}

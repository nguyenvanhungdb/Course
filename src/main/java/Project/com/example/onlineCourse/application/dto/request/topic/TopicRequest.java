package Project.com.example.onlineCourse.application.dto.request.topic;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TopicRequest {
  Long id;

  @NotNull
  @NotBlank
  @Size(min = 2, max = 255, message = "Name must be between 2 and 255 characters")
  String name;
}

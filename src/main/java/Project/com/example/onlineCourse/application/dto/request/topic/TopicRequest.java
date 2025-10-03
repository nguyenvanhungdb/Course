package Project.com.example.onlineCourse.application.dto.request.topic;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@RequiredArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class TopicRequest {

  @NotBlank
  @NotNull
  @Size(min = 1, max = 100, message = "Name must be between 1 and 100 characters")
  String name;

  @NotNull
  @NotBlank
  @Size(min = 1, max = 500, message = "Description must be between 1 and 500 characters")
  String description;

  @NotNull
  List<Long> courseIds;
}

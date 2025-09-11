package Project.com.example.onlineCourse.application.dto.request.author;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class AuthorRequest {

  @NotNull
  @NotBlank
  @Size(min = 1, max = 255, message = "Name must be between 1 and 255 characters")
  String name;

  int totalCourse;

  @Size(min = 1, max = 255, message = "Introduce must be between 0 and 255 characters")
  String introduce;
  LocalDateTime createdAt;
  LocalDateTime updatedAt;
  Long createdBy;
  Long updatedBy;

  @NotNull
  Long userId;

  @NotNull
  List<Long> courseIds;
}

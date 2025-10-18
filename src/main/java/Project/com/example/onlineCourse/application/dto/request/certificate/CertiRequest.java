package Project.com.example.onlineCourse.application.dto.request.certificate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class CertiRequest {
  @NotNull
  @Size(min = 1, max = 50, message = "Name must be between 1 and 50 characters")
  String name;

  @NotNull
  String image;

  @NotNull
  String fileName;

  @NotNull
  String fileType;

  @NotNull
  String downloadUrl;

  @NotNull
  Long courseId;
}

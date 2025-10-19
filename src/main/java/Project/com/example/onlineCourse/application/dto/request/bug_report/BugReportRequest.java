package Project.com.example.onlineCourse.application.dto.request.bug_report;

import jakarta.validation.constraints.NotBlank;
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
public class BugReportRequest {

  @Size(min = 1, max = 50, message = "Name must be between 1 and 50 characters")
  @NotBlank
  String functionError;

  @Size(min = 1, max = 500, message = "Message must be between 1 and 500 characters")
  @NotBlank
  String message;

  @NotBlank
  @Size(min = 1, max = 255, message = "url must be between 1 and 255 characters")
  String url;

  String fileUrl;
  String fileName;
  String fileType;

  @NotNull
  Long userId;
}

package Project.com.example.onlineCourse.application.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class BugReportResponse {
  Long id;
  String functionError;
  String message;
  String url;
  String fileUrl;
  String fileName;
  String fileType;
  LocalDateTime createdAt;
  LocalDateTime updatedAt;
  Long userId;
}

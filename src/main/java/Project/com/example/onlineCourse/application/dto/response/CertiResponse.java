package Project.com.example.onlineCourse.application.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class CertiResponse {
  Long id;
  String name;
  String image;
  String fileName;
  String fileType;
  String downloadUrl;
  LocalDateTime createdAt;
  LocalDateTime updatedAt;
  Long courseId;
}

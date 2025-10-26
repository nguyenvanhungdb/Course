package Project.com.example.onlineCourse.application.dto.response;

import Project.com.example.onlineCourse.domain.enums.ActionNotify;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class NotifyResponse {
  Long id;
  String text;
  ActionNotify actionType;
  String avatar;
  LocalDateTime createdAt;
  LocalDateTime updatedAt;
  Long senderId;
  List<Long> receiverUserIds;
}

package Project.com.example.onlineCourse.application.dto.response;

import Project.com.example.onlineCourse.domain.enums.ActiveStatus;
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
public class CommentResponse {
  Long id;
  String text;
  int sortIndex;
  LocalDateTime pinnedAt;
  ActiveStatus active;
  LocalDateTime createdAt;
  LocalDateTime updatedAt;
  List<Long> commentReactionIds;
  Long courseId;
  Long userId;
  Long parentCommentId;
  List<Long> childCommentIds;
}

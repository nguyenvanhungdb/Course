package Project.com.example.onlineCourse.application.dto.request.comment;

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
public class CommentRequest {
  @NotBlank
  @Size(min = 1, max = 2550, message = "Text must be between 1 and 255 characters")
  String text;

  @NotNull
  int sortIndex;
  Long commentReactionId;

  @NotNull
  Long userId;
  Long parentCommentId;

  @NotNull
  Long courseId;
  Long childCommentId;
}

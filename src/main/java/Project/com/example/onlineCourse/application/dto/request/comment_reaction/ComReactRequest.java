package Project.com.example.onlineCourse.application.dto.request.comment_reaction;

import Project.com.example.onlineCourse.domain.enums.ReactionStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class ComReactRequest {

  @NotNull
  Long commentId;

  @NotNull
  Long userId;
  ReactionStatus reaction;
}

package Project.com.example.onlineCourse.application.dto.request.notify;

import Project.com.example.onlineCourse.domain.enums.ActionNotify;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class NotifyRequest {

  @NotBlank
  @Size(min = 1, max = 255, message = "Title must be between 1 and 255 characters")
  String title;

  @NotBlank
  @Size(min = 1, max = 255, message = "Text must be between 1 and 500 characters")
  String text;
  ActionNotify actionType;

  @NotNull
  String avatar;

  Long senderId;// who can send notify(user)

  @NotEmpty(message = "receiverIds cannot be empty")
  List<Long> receiverUserIds;// who can receive notify(user)
}

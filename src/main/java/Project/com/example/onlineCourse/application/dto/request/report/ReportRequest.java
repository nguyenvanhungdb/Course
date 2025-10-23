package Project.com.example.onlineCourse.application.dto.request.report;

import Project.com.example.onlineCourse.domain.enums.ReactionStatus;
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
public class ReportRequest {

  @NotNull
  String type;

  @Size(min = 1, max = 255, message = "Reason must be between 1 and 255 characters")
  @NotBlank
  String reason;

  @NotNull
  ReactionStatus status;

  @NotNull
  Long userReportedId;
  @NotNull
  Long targetId;
}

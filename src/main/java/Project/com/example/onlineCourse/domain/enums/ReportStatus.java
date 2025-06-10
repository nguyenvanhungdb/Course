package Project.com.example.onlineCourse.domain.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum ReportStatus {
  PENDING(0),
  REVIEWING(1),
  APPROVED(2),
  REJECTED(3),
  RESOLVED(4),
  IGNORED(5);

  final int value;

  @JsonValue
  public int toValue() {
    return value;
  }
}

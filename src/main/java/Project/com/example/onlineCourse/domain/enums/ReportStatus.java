package Project.com.example.onlineCourse.domain.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum ReportStatus {
  PENDING(0),
  REVIEWING(1),
  APPROVED(2),
  REJECTED(3),
  RESOLVED(4),
  IGNORED(5);

  private final int value;

  ReportStatus(int value) {
    this.value = value;
  }

  @JsonValue
  public int toValue() {
    return value;
  }
}

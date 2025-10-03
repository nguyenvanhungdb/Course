package Project.com.example.onlineCourse.domain.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum VideoStatus {
  UPLOADED(0),
  PROCESSING(1),
  ENCODED(2),
  FAILED(3),
  PUBLISHED(4);

  private final int value;

  VideoStatus(int value) {
    this.value = value;
  }

  @JsonValue
  public int toValue() {
    return value;
  }
}

package Project.com.example.onlineCourse.domain.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum ResultStatus {
  TRUE(0),
  FALSE(1);

  private final int value;

  ResultStatus(int value) {
    this.value = value;
  }

  @JsonValue
  public int toValue() {
    return value;
  }
}

package Project.com.example.onlineCourse.domain.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum SectionType {
  TARGET(0),
  EXERCISE(1),
  RESULT(2);

  private final int value;

  SectionType(int value) {
    this.value = value;
  }

  @JsonValue
  public int toValue() {
    return value;
  }
}

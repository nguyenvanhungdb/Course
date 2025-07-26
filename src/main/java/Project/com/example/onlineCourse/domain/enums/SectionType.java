package Project.com.example.onlineCourse.domain.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum SectionType {
  TARGET(0),
  EXERCISE(1),
  RESULT(2);

  final int value;

  @JsonValue
  public int toValue() {
    return value;
  }
}

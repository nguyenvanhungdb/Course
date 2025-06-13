package Project.com.example.onlineCourse.domain.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum GenderStatus {
  MALE(0),
  FEMALE(1);

  final int value;

  @JsonValue
  public int toValue() {
    return value;
  }
}

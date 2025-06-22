package Project.com.example.onlineCourse.domain.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum AccountStatus {
  ACTIVE(0),
  INACTIVE(1),
  BANNED(2),
  SUSPENDED(3),
  LOOKED(4),
  DELETED(5),
  REJECTED(6);

  final int value;

  @JsonValue
  public int toValue() {
    return value;
  }
}

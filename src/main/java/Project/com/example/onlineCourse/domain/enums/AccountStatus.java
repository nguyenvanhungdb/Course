package Project.com.example.onlineCourse.domain.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum AccountStatus {
  ACTIVE(0),
  INACTIVE(1),
  BANNED(2),
  SUSPENDED(3),
  LOOKED(4),
  DELETED(5),
  REJECTED(6);

  private final int value;

  AccountStatus(int value) {
    this.value = value;
  }

  @JsonValue
  public int toValue() {
    return value;
  }
}

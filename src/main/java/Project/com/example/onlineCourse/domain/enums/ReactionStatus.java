package Project.com.example.onlineCourse.domain.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum ReactionStatus {
  LIKE(0),
  LOVE(1),
  HAHA(2),
  SAD(3),
  WOW(4),
  ANGRY(5);

  private final int value;

  ReactionStatus(int value) {
    this.value = value;
  }

  @JsonValue
  public int toValue() {
    return value;
  }
}

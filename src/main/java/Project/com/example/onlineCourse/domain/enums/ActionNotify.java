package Project.com.example.onlineCourse.domain.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum ActionNotify {
  COMMENT(0),
  REPLY(1),
  MENTION(2),
  REACTION(3),
  SYSTEM(4);

  private final int value;

  ActionNotify(int value) {
    this.value = value;
  }

  @JsonValue
  public int toValue() {
    return value;
  }
}

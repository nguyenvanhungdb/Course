package Project.com.example.onlineCourse.domain.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum RoleStatus {
  ADMIN(1),
  USER(0);

  private final int value;

  @JsonValue
  public int toValue() {
    return value;
  }
}

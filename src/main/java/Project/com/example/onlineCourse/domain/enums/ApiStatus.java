package Project.com.example.onlineCourse.domain.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum ApiStatus {
  SUCCESS(0),
  CREATED(1),
  UPDATED(2),
  DELETED(3),
  FAILED(4),
  ERROR(5),
  UNAUTHORIZED(6),
  FORBIDDEN(7),
  NOT_FOUND(8);

  private final int value;

  ApiStatus(int value) {
    this.value = value;
  }

  @JsonValue
  public int toValue() {
    return value;
  }
}

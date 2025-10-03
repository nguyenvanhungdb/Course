package Project.com.example.onlineCourse.domain.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum OrderStatus {
  PENDING(0),
  PAID(1),
  CONFIRMED(2),
  FAILED(3),
  CANCELLED(4),
  REFUNDED(5),
  EXPIRED(6);

  private final int value;

  OrderStatus(int value) {
    this.value = value;
  }

  @JsonValue
  public int toValue() {
    return value;
  }
}

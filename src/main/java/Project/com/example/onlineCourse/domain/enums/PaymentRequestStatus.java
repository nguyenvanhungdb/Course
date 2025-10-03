package Project.com.example.onlineCourse.domain.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum PaymentRequestStatus {
  CREATED(0),
  WAITING(1),
  PAID(2),
  FAILED(3),
  CANCELLED(4),
  EXPIRED(5);

  private final int value;

  PaymentRequestStatus(int value) {
    this.value = value;
  }

  @JsonValue
  public int toValue() {
    return value;
  }
}

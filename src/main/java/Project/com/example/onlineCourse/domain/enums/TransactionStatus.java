package Project.com.example.onlineCourse.domain.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum TransactionStatus {
  PENDING(0),
  SUCCESS(1),
  FAILED(2),
  CANCELLED(3),
  EXPIRED(4),
  REFUNDED(5),
  PROCESSING(6);

  private final int value;

  TransactionStatus(int value) {
    this.value = value;
  }

  @JsonValue
  public int toValue() {
    return value;
  }
}

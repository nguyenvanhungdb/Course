package Project.com.example.onlineCourse.domain.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum PaymentRequestStatus {
    CREATED(0),
    WAITING(1),
    PAID(2),
    FAILED(3),
    CANCELLED(4),
    EXPIRED(5);

     final int value;
}

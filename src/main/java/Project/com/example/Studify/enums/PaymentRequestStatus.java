package Project.com.example.Studify.enums;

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

    private final int value;
}

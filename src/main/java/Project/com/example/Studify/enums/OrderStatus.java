package Project.com.example.Studify.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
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
}

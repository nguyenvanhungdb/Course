package Project.com.example.Studify.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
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
}

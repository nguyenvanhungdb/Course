package Project.com.example.Studify.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum ReportStatus {
    PENDING(0),
    REVIEWING(1),
    APPROVED(2),
    REJECTED(3),
    RESOLVED(4),
    IGNORED(5);

    private final int value;
}

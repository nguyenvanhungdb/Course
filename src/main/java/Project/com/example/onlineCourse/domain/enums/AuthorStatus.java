package Project.com.example.onlineCourse.domain.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum AuthorStatus {
    ACTIVE(0),
    INACTIVE(1),
    PENDING_APPROVAL(2),
    BANNED(3),
    DELETED(4),
    SUSPENDED(5);

     final int value;
}

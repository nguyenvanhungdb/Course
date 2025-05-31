package Project.com.example.onlineCourse.domain.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum ReactionStatus {
    LIKE(0),
    LOVE(1),
    HAHA(2),
    SAD(3),
    WOW(4),
    ANGRY(5);

     final int value;
}

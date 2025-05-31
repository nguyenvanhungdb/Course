package Project.com.example.onlineCourse.domain.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum RoleStatus {
    ADMIN(0),
    CREATOR(1),
    USER(2);

     final int value;
}

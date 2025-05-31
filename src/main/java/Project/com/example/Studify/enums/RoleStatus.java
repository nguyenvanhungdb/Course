package Project.com.example.Studify.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum RoleStatus {
    ADMIN(0),
    CREATOR(1),
    USER(2);

    private final int value;
}

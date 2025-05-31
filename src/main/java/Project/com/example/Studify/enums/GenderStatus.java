package Project.com.example.Studify.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum GenderStatus {
    MALE(0),
    FEMALE(1);

    private final int value;
}

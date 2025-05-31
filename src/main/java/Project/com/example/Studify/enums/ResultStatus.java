package Project.com.example.Studify.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum ResultStatus {
    TRUE(0),
    FALSE(1);

    private final int value;
}

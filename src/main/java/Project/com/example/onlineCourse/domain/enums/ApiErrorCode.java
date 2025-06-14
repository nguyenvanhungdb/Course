package Project.com.example.onlineCourse.domain.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;

@FieldDefaults(level = AccessLevel.PRIVATE)
@RequiredArgsConstructor
@Getter
public enum ApiErrorCode {
    /*
     * COMMON*/
    UNAUTHENTICATED(HttpStatus.UNAUTHORIZED, "User not authenticated", "10"),
    FORBIDDEN(HttpStatus.FORBIDDEN, "User not authorized", "11"),
    RESOURCE_NOT_FOUND(HttpStatus.NOT_FOUND, "Resource not found", "15"),

    /*
     * COURSE*/
    COURSE_NOT_FOUND(HttpStatus.NOT_FOUND, "Course not found", "1001"),
    COURSE_EXIST(HttpStatus.BAD_REQUEST, "Course is exist", "1002");

    final HttpStatus status;
    final String message;
    final String code;
}

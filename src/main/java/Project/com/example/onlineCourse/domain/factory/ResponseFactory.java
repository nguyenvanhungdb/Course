package Project.com.example.onlineCourse.domain.factory;

import Project.com.example.onlineCourse.application.dto.response.course.ApiResponse;
import Project.com.example.onlineCourse.domain.enums.ApiErrorCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.util.Optional;

@Component
public class ResponseFactory {
  public ResponseEntity<ApiResponse<Object>> failedResponseFactory(ApiErrorCode apiErrorCode, Object data) {
    return ResponseEntity.status(apiErrorCode.getStatus().value()).body(ApiResponse.builder()
            .message(apiErrorCode.getMessage())
            .statusCode(apiErrorCode.getStatus().value())
            .code(apiErrorCode.getCode())
            .timestamp(Optional.of(new Timestamp(System.currentTimeMillis())))
            .data(data)
        .build());
  }
  public ResponseEntity<ApiResponse<Object>> successResponseFactory(Object data, String message, int status, Optional<Integer> statusCode) {
    return ResponseEntity.status(status).body(ApiResponse.builder()
        .message(message)
        .statusCode(statusCode.orElse(status))
        .code("")
        .timestamp(Optional.of(new Timestamp(System.currentTimeMillis())))
        .data(data)
        .build());
  }
}

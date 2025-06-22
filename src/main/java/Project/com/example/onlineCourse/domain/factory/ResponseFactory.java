package Project.com.example.onlineCourse.domain.factory;

import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.domain.enums.ApiErrorCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.util.Optional;

@Component
public class ResponseFactory {
  public ResponseEntity<ApiResponse<Object>> failedResponseFactory(Exception ex, Object data) {
    ApiErrorCode apiErrorCode = ApiErrorCode.RESOURCE_NOT_FOUND;
    return ResponseEntity.status(apiErrorCode.getStatus()).body(ApiResponse.builder()
        .message(ex.getMessage())
        .statusCode(apiErrorCode.getStatus().value())
        .code(apiErrorCode.getCode())
        .timestamp(Optional.of(new Timestamp(System.currentTimeMillis())))
        .data(data)
        .build());
  }

  public ResponseEntity<ApiResponse<Object>> successResponseFactory(Object data, String message, int status) {
    return ResponseEntity.status(status).body(ApiResponse.builder()
        .message(message)
        .code("")
        .timestamp(Optional.of(new Timestamp(System.currentTimeMillis())))
        .data(data)
        .build());
  }
}

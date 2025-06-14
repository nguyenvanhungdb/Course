package Project.com.example.onlineCourse.domain.exception;

import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.domain.enums.ApiErrorCode;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import jakarta.validation.ConstraintViolationException;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.List;

@AllArgsConstructor
@ControllerAdvice
@FieldDefaults(level = AccessLevel.PUBLIC)
public class GloballyExceptionHandler extends Exception {
    private final ResponseFactory responseFactory;

    /*
     * ResourceNotFoundException – Không tìm thấy tài nguyên
     * */
    @ExceptionHandler(value = NotFoundException.class)
    ResponseEntity<ApiResponse<Object>> handleResourceNotFoundException(Exception exception) {
        return responseFactory.failedResponseFactory(ApiErrorCode.RESOURCE_NOT_FOUND, null);
    }

    /*
    MethodArgumentNotValidException – Lỗi validation đầu vào
    */
    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    ResponseEntity<ApiResponse<Object>> handleMethodArgumentNotFoundValidException(MethodArgumentNotValidException exception) {
        List<String> errors = exception.getBindingResult().getFieldErrors()
                .stream()
                .map((err) -> err.getField() + ": " + err.getDefaultMessage())
                .toList();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST.value()).body(ApiResponse.builder()
                .code(exception.getMessage())
                .message(exception.getMessage())
                .data(errors)
                .statusCode(HttpStatus.BAD_REQUEST.value())
                .build());
    }

    /*
     * ConstraintViolationException – Validation ở @PathVariable hoặc @RequestParam
     */
    @ExceptionHandler(value = ConstraintViolationException.class)
    ResponseEntity<ApiResponse<Object>> handleConstraintViolationException(ConstraintViolationException exception) {
        List<String> errors = exception.getConstraintViolations()
                .stream()
                .map((violation) -> violation.getPropertyPath() + ":" + violation.getMessage())
                .toList();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST.value()).body(ApiResponse.builder()
                .code(exception.getMessage())
                .message(exception.getMessage())
                .statusCode(HttpStatus.BAD_REQUEST.value())
                .data(errors)
                .build());
    }
}

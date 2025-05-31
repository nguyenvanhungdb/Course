package Project.com.example.onlineCourse.domain.response;

import Project.com.example.onlineCourse.domain.enums.ApiStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ApiResponse<T> {
     ApiStatus status;
     String message;
     T data;
}

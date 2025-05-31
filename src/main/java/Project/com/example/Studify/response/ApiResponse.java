package Project.com.example.Studify.response;

import Project.com.example.Studify.enums.ApiStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ApiResponse<T> {
    private ApiStatus status;
    private String message;
    private T data;
}

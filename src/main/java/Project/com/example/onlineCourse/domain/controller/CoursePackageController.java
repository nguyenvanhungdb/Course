package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.course_package.CoursePackageRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.CoursePackageResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.course_package.CoursePackageService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("${api.prefix}/course-packages")
public class CoursePackageController {
  private final CoursePackageService coursePackageService;
  private final ResponseFactory responseFactory;

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createPackage(@Valid @RequestBody CoursePackageRequest request) {
    CoursePackageResponse response = coursePackageService.createPackage(request);
    return responseFactory.successResponseFactory(response, "Package created successfully", 201);
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getPackageById(@PathVariable Long id) {
    CoursePackageResponse response = coursePackageService.getPackageById(id);
    return responseFactory.successResponseFactory(response, "Package found successfully", 200);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updatePackage(@PathVariable Long id,
                                                           @Valid @RequestBody CoursePackageRequest request) {
    CoursePackageResponse response = coursePackageService.updatePackage(id, request);
    return responseFactory.successResponseFactory(response, "Package updated successfully", 200);
  }
  
  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deletePackage(@PathVariable Long id) {
    coursePackageService.deletePackage(id);
    return responseFactory.successResponseFactory(null, "Package deleted successfully", 200);
  }


}

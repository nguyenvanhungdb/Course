package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.role.RoleRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.RoleResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.role.RoleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("${api.prefix}/roles")
public class RoleController {
  private final RoleService roleService;
  private final ResponseFactory responseFactory;

  @GetMapping("")
  public ResponseEntity<ApiResponse<Object>> getRoleByName(@RequestParam String name) {
    RoleResponse response = roleService.getRoleByName(name);
    return responseFactory.successResponseFactory(response, "Get role by name success", 200);
  }

  @GetMapping("/all")
  public ResponseEntity<ApiResponse<Object>> getAllRoles() {
    List<RoleResponse> responses = roleService.getAllRoles();
    return responseFactory.successResponseFactory(responses, "Get all roles success", 200);
  }

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createRole(@RequestBody @Valid RoleRequest request) {
    RoleResponse response = roleService.createRole(request);
    return responseFactory.successResponseFactory(response, "Create role success", 201);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateRole(@RequestBody @Valid RoleRequest request, @PathVariable Long id) {
    RoleResponse response = roleService.updateRole(id, request);
    return responseFactory.successResponseFactory(response, "Update role success", 200);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteRole(@PathVariable Long id) {
    roleService.deleteRole(id);
    return responseFactory.successResponseFactory(null, "Delete role success", 204);
  }

}

package Project.com.example.onlineCourse.domain.service.role;

import Project.com.example.onlineCourse.application.dto.request.role.RoleRequest;
import Project.com.example.onlineCourse.application.dto.response.RoleResponse;

import java.util.List;

public interface IRoleService {
  RoleResponse getRoleByName(String name);

  List<RoleResponse> getAllRoles();

  RoleResponse createRole(RoleRequest request);

  RoleResponse updateRole(Long id, RoleRequest request);

  void deleteRole(Long id);

}

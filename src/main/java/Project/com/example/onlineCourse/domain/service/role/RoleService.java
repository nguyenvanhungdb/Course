package Project.com.example.onlineCourse.domain.service.role;


import Project.com.example.onlineCourse.application.dto.request.role.RoleRequest;
import Project.com.example.onlineCourse.application.dto.response.RoleResponse;
import Project.com.example.onlineCourse.domain.entity.Role;
import Project.com.example.onlineCourse.domain.entity.UserRole;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.RoleRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.role.RoleMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleService implements IRoleService {
  private final RoleRepository roleRepository;
  private final RoleMapper roleMapper;

  @Override
  public RoleResponse getRoleByName(String name) {
    Role role = roleRepository.findByName(name).orElseThrow(() -> new RuntimeException("Role not found"));
    return roleMapper.toRoleResponse(role);
  }

  @Override
  public List<RoleResponse> getAllRoles() {
    List<Role> roles = roleRepository.findAll();
    return roleMapper.toRoleResponseList(roles);
  }

  @Override
  public RoleResponse createRole(RoleRequest request) {
    Role role = roleMapper.toRole(request);
    UserRole userRole = new UserRole();
    userRole.setRole(role);
    return roleMapper.toRoleResponse(roleRepository.save(role));
  }

  @Override
  public RoleResponse updateRole(Long id, RoleRequest request) {
    Role role = roleRepository.findById(id).orElseThrow(() -> new NotFoundException("Role not found"));
    roleMapper.updateRoleFromRequest(request, role);
    return roleMapper.toRoleResponse(roleRepository.save(role));
  }

  @Override
  public void deleteRole(Long id) {
    Role role = roleRepository.findById(id).orElseThrow(() -> new NotFoundException("Role not found"));
    roleRepository.delete(role);
  }
}

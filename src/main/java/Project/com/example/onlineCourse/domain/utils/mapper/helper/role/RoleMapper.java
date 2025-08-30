package Project.com.example.onlineCourse.domain.utils.mapper.helper.role;

import Project.com.example.onlineCourse.application.dto.request.role.RoleRequest;
import Project.com.example.onlineCourse.application.dto.response.RoleResponse;
import Project.com.example.onlineCourse.domain.entity.Role;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = {RoleMapperHelper.class})
public interface RoleMapper {
  Role toRole(RoleRequest request);

  RoleResponse toRoleResponse(Role role);

  List<RoleResponse> toRoleResponseList(List<Role> roles);

  void updateRoleFromRequest(RoleRequest request, @MappingTarget Role role);
}

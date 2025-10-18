package Project.com.example.onlineCourse.domain.service.user_package;

import Project.com.example.onlineCourse.application.dto.request.user_package.UserPackageRequest;
import Project.com.example.onlineCourse.application.dto.response.UserPackageResponse;

public interface IUserPackageService {
  UserPackageResponse addUserAndPackage(UserPackageRequest request);

}

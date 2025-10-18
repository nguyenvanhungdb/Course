package Project.com.example.onlineCourse.domain.service.user_package;

import Project.com.example.onlineCourse.application.dto.request.user_package.UserPackageRequest;
import Project.com.example.onlineCourse.application.dto.response.UserPackageResponse;
import Project.com.example.onlineCourse.domain.entity.UserPackage;
import Project.com.example.onlineCourse.domain.repository.UserPackageRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.user_package.UserPackageMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserPackageService implements IUserPackageService {
  private final UserPackageMapper userPackageMapper;
  private final UserPackageRepository userPackageRepository;

  @Override
  public UserPackageResponse addUserAndPackage(UserPackageRequest request) {
    UserPackage userPackage = userPackageMapper.toUserPackage(request);
    return userPackageMapper.toUserPackageResponse(userPackageRepository.save(userPackage));
  }
}

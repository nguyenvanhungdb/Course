package Project.com.example.onlineCourse.domain.service.lecVideo;

import Project.com.example.onlineCourse.application.dto.request.lecture_video.LecVidRequest;
import Project.com.example.onlineCourse.application.dto.request.lecture_video.VideoRequest;
import Project.com.example.onlineCourse.application.dto.response.LecVidResponse;

import java.util.List;

public interface ILecVidService {
  LecVidResponse create(LecVidRequest lecVidRequest);

  void deleteById(Long id);

  LecVidResponse updateById(Long id, LecVidRequest lecVidRequest);

  LecVidResponse getByLecVidId(Long id);

  List<LecVidResponse> getAllLecVidsBySectionId(Long sectionId);

  LecVidResponse updateVideoUrl(Long id, VideoRequest videoRequest);

  List<LecVidResponse> getAllLecVidsByCourseId(Long courseId);
}

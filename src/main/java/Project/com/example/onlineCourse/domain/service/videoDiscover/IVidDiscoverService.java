package Project.com.example.onlineCourse.domain.service.videoDiscover;

import Project.com.example.onlineCourse.application.dto.request.video_discover.VidDisRequest;
import Project.com.example.onlineCourse.application.dto.response.VidDisResponse;

import java.util.List;

public interface IVidDiscoverService {
  VidDisResponse getVidDisById(Long id);

  VidDisResponse createVidDis(VidDisRequest request);

  VidDisResponse updateVidDis(Long id, VidDisRequest request);

  void deleteVidDis(Long id);

  List<VidDisResponse> getAllByLectureVideoId(Long lectureVideoId);

  List<VidDisResponse> getAllByLectureSlideId(Long lectureSlideId);
}

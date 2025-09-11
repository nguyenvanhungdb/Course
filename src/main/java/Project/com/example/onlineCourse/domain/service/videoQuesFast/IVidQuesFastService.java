package Project.com.example.onlineCourse.domain.service.videoQuesFast;

import Project.com.example.onlineCourse.application.dto.request.video_question_fast.VidQuesFastRequest;
import Project.com.example.onlineCourse.application.dto.response.VidQuesFastResponse;

import java.util.List;

public interface IVidQuesFastService {
  VidQuesFastResponse getVidQuesFastById(Long id);

  VidQuesFastResponse createVidQuesFast(VidQuesFastRequest request);

  VidQuesFastResponse updateVidQuesFast(Long id, VidQuesFastRequest request);

  void deleteVidQuesFast(Long id);

  List<VidQuesFastResponse> getAllByLectureVideoId(Long lectureVideoId);

  List<VidQuesFastResponse> getAllByLectureSlideId(Long lectureSlideId);
}

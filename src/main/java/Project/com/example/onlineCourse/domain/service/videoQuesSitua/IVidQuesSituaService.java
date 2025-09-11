package Project.com.example.onlineCourse.domain.service.videoQuesSitua;

import Project.com.example.onlineCourse.application.dto.request.video_question_situation.VidQuesSituaRequest;
import Project.com.example.onlineCourse.application.dto.response.VidQuesSituaResponse;

import java.util.List;

public interface IVidQuesSituaService {
  VidQuesSituaResponse getVidQuesSituaById(Long id);

  VidQuesSituaResponse createVidQuesSitua(VidQuesSituaRequest request);

  VidQuesSituaResponse updateVidQuesSitua(Long id, VidQuesSituaRequest request);

  void deleteVidQuesSitua(Long id);

  List<VidQuesSituaResponse> getAllByLectureVideoId(Long lectureVideoId);

  List<VidQuesSituaResponse> getAllByLectureSlideId(Long lectureSlideId);
}

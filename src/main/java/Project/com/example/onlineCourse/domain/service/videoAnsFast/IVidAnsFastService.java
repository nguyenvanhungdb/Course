package Project.com.example.onlineCourse.domain.service.videoAnsFast;

import Project.com.example.onlineCourse.application.dto.request.video_answer_fast.VideoAnswerFastRequest;
import Project.com.example.onlineCourse.application.dto.response.VidAnsFastResponse;

import java.util.List;

public interface IVidAnsFastService {
  VidAnsFastResponse getVidAnsFastById(Long id);

  VidAnsFastResponse createVidAnsFast(VideoAnswerFastRequest request);

  VidAnsFastResponse updateVidAnsFast(Long id, VideoAnswerFastRequest request);

  void deleteVidAnsFast(Long id);

  List<VidAnsFastResponse> getAllByVideoQuestionFastId(Long videoQuestionFastId);
}

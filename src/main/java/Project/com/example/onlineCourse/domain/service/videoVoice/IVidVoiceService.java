package Project.com.example.onlineCourse.domain.service.videoVoice;

import Project.com.example.onlineCourse.application.dto.request.video_voice.VidVoiceRequest;
import Project.com.example.onlineCourse.application.dto.response.VidVoiceResponse;

import java.util.List;

public interface IVidVoiceService {
  VidVoiceResponse getVidVoiceById(Long id);

  VidVoiceResponse createVidVoice(VidVoiceRequest request);

  VidVoiceResponse updateVidVoice(Long id, VidVoiceRequest request);

  void deleteVidVoice(Long id);

  List<VidVoiceResponse> getAllByLectureSlideId(Long lectureSlideId);

  List<VidVoiceResponse> getAllByLectureVideoId(Long lectureVideoId);
}

package Project.com.example.onlineCourse.domain.service.videoAnswer;

import Project.com.example.onlineCourse.application.dto.request.video_answer.VideoAnswerRequest;
import Project.com.example.onlineCourse.application.dto.response.VideoAnswerResponse;

import java.util.List;

public interface IVidAnswerService {
  VideoAnswerResponse getVideoAnswerById(Long id);

  VideoAnswerResponse createVideoAnswer(VideoAnswerRequest request);

  VideoAnswerResponse updateVideoAnswer(Long id, VideoAnswerRequest request);

  void deleteVideoAnswer(Long id);

  List<VideoAnswerResponse> getAllByVideoQuestionSituationId(Long videoQuestionSituationId);
}

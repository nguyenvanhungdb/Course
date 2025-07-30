package Project.com.example.onlineCourse.domain.service.videoAnswer1;

import Project.com.example.onlineCourse.application.dto.request.video_answer_1.VideoAnswer1Request;
import Project.com.example.onlineCourse.application.dto.response.VideoAnswer1Response;

import java.util.List;

public interface IVidAnswer1Service {
  VideoAnswer1Response getVideoAnswer1ById(Long id);

  VideoAnswer1Response createVideoAnswer1(VideoAnswer1Request request);

  VideoAnswer1Response updateVideoAnswer1(Long id, VideoAnswer1Request request);

  void deleteVideoAnswer1(Long id);

  List<VideoAnswer1Response> getAllByVideoQuestionSituation1Id(Long videoQuestionSituation1Id);
}

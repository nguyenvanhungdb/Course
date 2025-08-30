package Project.com.example.onlineCourse.domain.service.videoAnswer1;

import Project.com.example.onlineCourse.application.dto.request.video_answer_1.VideoAnswer1Request;
import Project.com.example.onlineCourse.application.dto.response.VideoAnswer1Response;
import Project.com.example.onlineCourse.domain.entity.VideoAnswer1;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.VidQuesSituaRepository;
import Project.com.example.onlineCourse.domain.repository.VideoAnswer1Repository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.vidAnswer1.VidAnswer1Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VidAnswer1Service implements IVidAnswer1Service {
  private final VideoAnswer1Repository videoAnswer1Repository;
  private final VidAnswer1Mapper vidAnswer1Mapper;
  private final VidQuesSituaRepository vidQuesSituaRepository;

  @Override
  public VideoAnswer1Response getVideoAnswer1ById(Long id) {
    VideoAnswer1 response = videoAnswer1Repository.findById(id)
            .orElseThrow(() -> new NotFoundException("VideoAnswer1 not found"));
    return vidAnswer1Mapper.toVidAnswer1Response(response);
  }

  @Override
  public VideoAnswer1Response createVideoAnswer1(VideoAnswer1Request request) {
    VideoAnswer1 reponse = vidAnswer1Mapper.toVideoAnswer1(request);
    reponse.setVideoQuestionSituation1(vidQuesSituaRepository.findById(request.getVideoQuestionSituation1Id())
            .orElseThrow(() -> new NotFoundException("VideoQuestionSituation1 not found")));
    return vidAnswer1Mapper.toVidAnswer1Response(videoAnswer1Repository.save(reponse));
  }

  @Override
  public VideoAnswer1Response updateVideoAnswer1(Long id, VideoAnswer1Request request) {
    VideoAnswer1 reponse = videoAnswer1Repository.findById(id)
            .orElseThrow(() -> new NotFoundException("VideoAnswer1 not found"));
    if (request.getVideoQuestionSituation1Id() != null) {
      reponse.setVideoQuestionSituation1(vidQuesSituaRepository.findById(request.getVideoQuestionSituation1Id())
              .orElseThrow(() -> new NotFoundException("VideoQuestionSituation1 not found")));
    }
    vidAnswer1Mapper.updateVideoAnswer1FromRequest(request, reponse);
    return vidAnswer1Mapper.toVidAnswer1Response(videoAnswer1Repository.save(reponse));
  }


  @Override
  public void deleteVideoAnswer1(Long id) {
    VideoAnswer1 videoAnswer1 = videoAnswer1Repository.findById(id)
            .orElseThrow(() -> new NotFoundException("VideoAnswer1 not found"));
    videoAnswer1Repository.delete(videoAnswer1);
  }

  @Override
  public List<VideoAnswer1Response> getAllByVideoQuestionSituation1Id(Long id) {
    List<VideoAnswer1> responses = videoAnswer1Repository.findAllByVideoQuestionSituation1Id(id);
    return vidAnswer1Mapper.toVidAnswer1ResponseList(responses);
  }

}

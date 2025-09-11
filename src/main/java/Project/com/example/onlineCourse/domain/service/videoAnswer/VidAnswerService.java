package Project.com.example.onlineCourse.domain.service.videoAnswer;

import Project.com.example.onlineCourse.application.dto.request.video_answer.VideoAnswerRequest;
import Project.com.example.onlineCourse.application.dto.response.VideoAnswerResponse;
import Project.com.example.onlineCourse.domain.entity.VideoAnswer;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.VidQuesSituaRepository;
import Project.com.example.onlineCourse.domain.repository.VideoAnswerRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.vidAnswer.IVidAnswerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VidAnswerService implements IVidAnswerService {
  private final VideoAnswerRepository videoAnswerRepository;
  private final VidQuesSituaRepository vidQuesSituaRepository;
  private final IVidAnswerMapper vidAnswerMapper;

  @Override
  public VideoAnswerResponse getVideoAnswerById(Long id) {
    VideoAnswer response = videoAnswerRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("VideoAnswer1 not found"));
    return vidAnswerMapper.toVidAnswerResponse(response);
  }

  @Override
  public VideoAnswerResponse createVideoAnswer(VideoAnswerRequest request) {
    VideoAnswer reponse = vidAnswerMapper.toVideoAnswer(request);
    reponse.setVideoQuestionSituation(vidQuesSituaRepository.findById(request.getVideoQuestionSituationId())
            .orElseThrow(() -> new NotFoundException("VideoQuestionSituation not found")));
    return vidAnswerMapper.toVidAnswerResponse(videoAnswerRepository.save(reponse));
  }

  @Override
  public VideoAnswerResponse updateVideoAnswer(Long id, VideoAnswerRequest request) {
    VideoAnswer reponse = videoAnswerRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("VideoAnswer not found"));
    if (request.getVideoQuestionSituationId() != null) {
      reponse.setVideoQuestionSituation(vidQuesSituaRepository.findById(request.getVideoQuestionSituationId())
              .orElseThrow(() -> new NotFoundException("VideoQuestionSituation not found")));
    }
    vidAnswerMapper.updateVideoAnswerFromRequest(request, reponse);
    return vidAnswerMapper.toVidAnswerResponse(videoAnswerRepository.save(reponse));
  }


  @Override
  public void deleteVideoAnswer(Long id) {
    VideoAnswer videoAnswer = videoAnswerRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("VideoAnswer not found"));
    videoAnswerRepository.delete(videoAnswer);
  }

  @Override
  public List<VideoAnswerResponse> getAllByVideoQuestionSituationId(Long id) {
    List<VideoAnswer> responses = videoAnswerRepository.findAllByVideoQuestionSituationId(id);
    return vidAnswerMapper.toVidAnswerResponseList(responses);
  }
}

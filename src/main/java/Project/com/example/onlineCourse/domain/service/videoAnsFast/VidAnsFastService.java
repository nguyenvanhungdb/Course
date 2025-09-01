package Project.com.example.onlineCourse.domain.service.videoAnsFast;

import Project.com.example.onlineCourse.application.dto.request.video_answer_fast.VideoAnswerFastRequest;
import Project.com.example.onlineCourse.application.dto.response.VidAnsFastResponse;
import Project.com.example.onlineCourse.domain.entity.VideoAnswerFast;
import Project.com.example.onlineCourse.domain.entity.VideoQuestionFast;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.VidAnsFastRepository;
import Project.com.example.onlineCourse.domain.repository.VidQuesFastRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.vidAnwserFast.IVidAnsFastMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VidAnsFastService implements IVidAnsFastService {
  private final VidAnsFastRepository vidAnsFastRepository;
  private final VidQuesFastRepository vidQuesFastRepository;
  private final IVidAnsFastMapper vidAnsFastMapper;

  @Override
  public VidAnsFastResponse getVidAnsFastById(Long id) {
    VideoAnswerFast video = vidAnsFastRepository
            .findById(id).orElseThrow(() -> new NotFoundException("Video Answer Fast not found with id: " + id));
    return vidAnsFastMapper.toVidAnsFastResponse(video);
  }

  @Override
  public VidAnsFastResponse createVidAnsFast(VideoAnswerFastRequest request) {
    VideoAnswerFast video = vidAnsFastMapper.toVideoAnswerFast(request);
    return vidAnsFastMapper.toVidAnsFastResponse(vidAnsFastRepository.save(video));
  }

  @Override
  public VidAnsFastResponse updateVidAnsFast(Long id, VideoAnswerFastRequest request) {
    VideoAnswerFast video = vidAnsFastRepository
            .findById(id).orElseThrow(() -> new NotFoundException("Video Answer Fast not found with id: " + id));
    vidAnsFastMapper.updateVideoAnswerFastFromRequest(request, video);
    return vidAnsFastMapper.toVidAnsFastResponse(vidAnsFastRepository.save(video));
  }

  @Override
  public void deleteVidAnsFast(Long id) {
    VideoAnswerFast video = vidAnsFastRepository
            .findById(id).orElseThrow(() -> new NotFoundException("Video Answer Fast not found with id: " + id));
    vidAnsFastRepository.delete(video);
  }

  @Override
  public List<VidAnsFastResponse> getAllByVideoQuestionFastId(Long videoQuestionFastId) {
    VideoQuestionFast video = vidQuesFastRepository.findById(videoQuestionFastId)
            .orElseThrow(() -> new NotFoundException("Video Question Fast not found with id: " + videoQuestionFastId));
    List<VideoAnswerFast> videoAnswer = vidAnsFastRepository.findByVideoQuestionFast(video);
    return vidAnsFastMapper.toListVidAnsFastResponse(videoAnswer);
  }
}

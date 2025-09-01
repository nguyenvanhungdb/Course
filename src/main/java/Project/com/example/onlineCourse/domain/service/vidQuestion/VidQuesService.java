package Project.com.example.onlineCourse.domain.service.vidQuestion;

import Project.com.example.onlineCourse.application.dto.request.video_question.VidQuesRequest;
import Project.com.example.onlineCourse.application.dto.response.VidQuesResponse;
import Project.com.example.onlineCourse.domain.entity.VideoQuestion;
import Project.com.example.onlineCourse.domain.repository.VidQuesRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.vidQuestion.VidQuesMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VidQuesService implements IVidQuesService {
  private final VidQuesRepository vidQuesRepository;
  private final VidQuesMapper vidQuesMapper;

  @Override
  public VidQuesResponse createVidQues(VidQuesRequest request) {
    VideoQuestion videoQuestion = vidQuesMapper.toVideoQuestion(request);
    return vidQuesMapper.toVidQuesResponse(vidQuesRepository.save(videoQuestion));
  }

  @Override
  public VidQuesResponse updateVidQues(Long id, VidQuesRequest request) {
    VideoQuestion video = vidQuesRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Video question not found"));
    vidQuesMapper.updateVideoQuestionFromRequest(request, video);
    return vidQuesMapper.toVidQuesResponse(vidQuesRepository.save(video));
  }

  @Override
  public VidQuesResponse getVidQuesById(Long id) {
    VideoQuestion video = vidQuesRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Video question not found"));
    return vidQuesMapper.toVidQuesResponse(video);
  }

  @Override
  public void deleteVidQues(Long id) {
    VideoQuestion video = vidQuesRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Video question not found"));
    vidQuesRepository.delete(video);
  }

  @Override
  public List<VidQuesResponse> getAllVidQuesBySituationId(Long situationId) {
    List<VideoQuestion> videos = vidQuesRepository.findAllByVideoQuestionSituation1Id(situationId);
    return vidQuesMapper.toVidQuesResponseList(videos);
  }

//  @Override
//  public List<VidQuesResponse> getAllAnswerByVidQuesId(Long id) {
//    List<VideoQuestion> videos = vidQuesRepository.findAllByVideoAnswer2Id(id);
//    return vidQuesMapper.toVidQuesResponseList(videos);
//  }

}

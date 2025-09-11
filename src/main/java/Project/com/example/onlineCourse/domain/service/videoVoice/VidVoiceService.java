package Project.com.example.onlineCourse.domain.service.videoVoice;

import Project.com.example.onlineCourse.application.dto.request.video_voice.VidVoiceRequest;
import Project.com.example.onlineCourse.application.dto.response.VidVoiceResponse;
import Project.com.example.onlineCourse.domain.entity.VideoVoice;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.VidVoiceRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.vidVoice.VidVoiceMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VidVoiceService implements IVidVoiceService {
  private final VidVoiceRepository vidVoiceRepository;
  private final VidVoiceMapper vidVoiceMapper;

  @Override
  public VidVoiceResponse getVidVoiceById(Long id) {
    VideoVoice video = vidVoiceRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Video Voice not found with id: " + id));
    return vidVoiceMapper.toVidVoiceResponse(video);
  }

  @Override
  public VidVoiceResponse createVidVoice(VidVoiceRequest request) {
    VideoVoice video = vidVoiceMapper.toVideoVoice(request);
    return vidVoiceMapper.toVidVoiceResponse(vidVoiceRepository.save(video));
  }

  @Override
  public VidVoiceResponse updateVidVoice(Long id, VidVoiceRequest request) {
    VideoVoice existingVideo = vidVoiceRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Video Voice not found with id: " + id));
    vidVoiceMapper.updateVideoVoiceFromRequest(request, existingVideo);
    return vidVoiceMapper.toVidVoiceResponse(vidVoiceRepository.save(existingVideo));
  }

  @Override
  public void deleteVidVoice(Long id) {
    VideoVoice existingVideo = vidVoiceRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Video Voice not found with id: " + id));
    vidVoiceRepository.delete(existingVideo);
  }

  @Override
  public List<VidVoiceResponse> getAllByLectureSlideId(Long lectureSlideId) {
    List<VideoVoice> videos = vidVoiceRepository.findAllByLectureSlideId(lectureSlideId);
    return vidVoiceMapper.toListVidVoiceResponse(videos);
  }

  @Override
  public List<VidVoiceResponse> getAllByLectureVideoId(Long lectureVideoId) {
    List<VideoVoice> videos = vidVoiceRepository.findAllByLectureVideoId(lectureVideoId);
    return vidVoiceMapper.toListVidVoiceResponse(videos);
  }
}

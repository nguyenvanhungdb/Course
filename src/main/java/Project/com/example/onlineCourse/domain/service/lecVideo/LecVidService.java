package Project.com.example.onlineCourse.domain.service.lecVideo;

import Project.com.example.onlineCourse.application.dto.request.lecture_video.LecVidRequest;
import Project.com.example.onlineCourse.application.dto.request.lecture_video.VideoRequest;
import Project.com.example.onlineCourse.application.dto.response.LecVidResponse;
import Project.com.example.onlineCourse.domain.entity.LectureVideo;
import Project.com.example.onlineCourse.domain.entity.Section;
import Project.com.example.onlineCourse.domain.enums.VideoStatus;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.LecVidRepository;
import Project.com.example.onlineCourse.domain.repository.SectionRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.lecVideo.LecVidMapper;
import Project.com.example.onlineCourse.infrastructure.dto.LectureVideoEvent;
import Project.com.example.onlineCourse.infrastructure.service.LectureVideoProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LecVidService implements ILecVidService {
  private final LecVidRepository lecVidRepository;
  private final LecVidMapper lecVidMapper;
  private final SectionRepository sectionRepository;
  private final LectureVideoProducer lectureVideoProducer;

  @Override
  public LecVidResponse create(LecVidRequest request) {
    Section section = sectionRepository.findById(request.getSectionId())
            .orElseThrow(() -> new NotFoundException("Section not found"));
    LectureVideo lectureVideo = lecVidMapper.toLectureVideo(request);
    lectureVideo.setSection(section);
    lectureVideo.setStatus(VideoStatus.UPLOADED);

    // kafka thread will listen to upload event and change status to ENCODED
    LectureVideoEvent event = new LectureVideoEvent(
            lectureVideo.getId(),
            null,
            lectureVideo.getDownloadUrl(),
            lectureVideo.getStatus().name());
    lectureVideoProducer.sendLectureVideoUploadedEvent(event);

    return lecVidMapper.toLecVidResponse(lecVidRepository.save(lectureVideo));
  }

  @Override
  public void deleteById(Long id) {
    LectureVideo lectureVideo = lecVidRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Lecture Video not found"));
    lecVidRepository.delete(lectureVideo);
  }

  @Override
  public LecVidResponse updateById(Long id, LecVidRequest lecVidRequest) {
    LectureVideo lectureVideo = lecVidRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Lecture Video not found"));
    lecVidMapper.updateLectureVideoFromRequest(lecVidRequest, lectureVideo);
    LectureVideo updatedLectureVideo = lecVidRepository.save(lectureVideo);
    return lecVidMapper.toLecVidResponse(updatedLectureVideo);
  }

  @Override
  public LecVidResponse getByLecVidId(Long id) {
    LectureVideo lectureVideo = lecVidRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Lecture Video not found"));
    return lecVidMapper.toLecVidResponse(lectureVideo);
  }

  @Override
  public List<LecVidResponse> getAllLecVidsBySectionId(Long sectionId) {
    List<LectureVideo> lectureVideos = lecVidRepository.findAllBySectionId(sectionId);
    return lecVidMapper.toLecVidResponseList(lectureVideos);
  }

  @Override
  public LecVidResponse updateVideoUrl(Long id, VideoRequest videoRequest) {
    LectureVideo lectureVideo = lecVidRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Lecture Video not found"));
    lectureVideo.setDownloadUrl(videoRequest.getDownloadUrl());
    lectureVideo.setThumbnailUrl(videoRequest.getThumbnailUrl());
    lectureVideo.setFileName(videoRequest.getFileName());
    lectureVideo.setFileType(videoRequest.getFileType());
    LectureVideo lectureVideoUpdated = lecVidRepository.save(lectureVideo);
    return lecVidMapper.toLecVidResponse(lectureVideoUpdated);
  }

  @Override
  public List<LecVidResponse> getAllLecVidsByCourseId(Long courseId) {
    List<LectureVideo> lectureVideos = lecVidRepository.findAllBySection_CourseId(courseId);
    return lecVidMapper.toLecVidResponseList(lectureVideos);
  }
}

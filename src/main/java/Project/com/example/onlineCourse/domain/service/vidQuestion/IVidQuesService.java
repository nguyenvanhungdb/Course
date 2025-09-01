package Project.com.example.onlineCourse.domain.service.vidQuestion;

import Project.com.example.onlineCourse.application.dto.request.video_question.VidQuesRequest;
import Project.com.example.onlineCourse.application.dto.response.VidQuesResponse;

import java.util.List;

public interface IVidQuesService {
  VidQuesResponse createVidQues(VidQuesRequest request);

  VidQuesResponse updateVidQues(Long id, VidQuesRequest request);

  VidQuesResponse getVidQuesById(Long id);

  void deleteVidQues(Long id);

  List<VidQuesResponse> getAllVidQuesBySituationId(Long situationId);

//  List<VidQuesResponse> getAllAnswerByVidQuesId(Long vidQuesId);
}

package Project.com.example.onlineCourse.domain.service.tag;

import Project.com.example.onlineCourse.application.dto.request.Tag.TagRequest;
import Project.com.example.onlineCourse.application.dto.response.TagResponse;
import Project.com.example.onlineCourse.domain.entity.Tag;

import java.util.Set;

public interface ITagService {
  public Set<TagResponse> getTags();

  public TagResponse getTagById(Long tagId);

  public TagResponse updateTag(TagRequest tag, Long tagId);

  public TagResponse createTag(TagRequest tagRequest);

  public void deleteTag(Long tagId);
}

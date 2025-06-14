package Project.com.example.onlineCourse.domain.service.tag;

import Project.com.example.onlineCourse.application.dto.request.Tag.TagRequest;
import Project.com.example.onlineCourse.domain.entity.Tag;

import java.util.Set;

public interface ITagService {
  public Set<Tag> getTags();

  public Tag getTagById(Long tagId);

  public Tag updateTag(TagRequest tag, Long tagId);

  public Tag createTag(String tagName);

  public void deleteTag(Long tagId);
}

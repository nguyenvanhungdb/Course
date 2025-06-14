package Project.com.example.onlineCourse.domain.service.tag;

import Project.com.example.onlineCourse.application.dto.request.Tag.TagRequest;
import Project.com.example.onlineCourse.domain.entity.Tag;
import Project.com.example.onlineCourse.domain.repository.TagRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Slf4j
@Service
@RequiredArgsConstructor

public class TagService implements ITagService {
  private final TagRepository tagRepository;

  //  TODO: phân trang sau
  @Override
  public Set<Tag> getTags() {
    return new HashSet<>(tagRepository.findAll());
  }

  @Override
  public Tag getTagById(Long tagId) {
    return tagRepository.findById(tagId).orElseThrow(() -> new RuntimeException("Tag not found"));
  }

  @Transactional
  @Override
  public Tag createTag(String tagName) {
    if (tagName == null || tagName.trim().isEmpty()) {
      throw new RuntimeException("Tag name is empty");
    }
    Tag existingTag = tagRepository.findByName(tagName.trim());
    if (existingTag != null && tagName.trim().equalsIgnoreCase(existingTag.getName())) {
      throw new RuntimeException("Tag name already exists");
    }

    Tag tag = new Tag();
    tag.setName(tagName.trim());
    return tagRepository.save(tag);
  }

  @Transactional
  @Override
  public Tag updateTag(TagRequest tagRequest, Long tagId) {
    Tag tag = tagRepository.findById(tagId).orElseThrow(() -> new RuntimeException("Tag not found"));
    tag.setName(tagRequest.getName());
    return tagRepository.save(tag);
  }


  @Transactional
  @Override
  public void deleteTag(Long tagId) {
    tagRepository.findById(tagId).ifPresentOrElse(tagRepository::delete, () -> {
      throw new RuntimeException("Tag not found with id: " + tagId);
    });
  }
}

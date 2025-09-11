package Project.com.example.onlineCourse.domain.service.tag;

import Project.com.example.onlineCourse.application.dto.request.Tag.TagRequest;
import Project.com.example.onlineCourse.application.dto.response.TagResponse;
import Project.com.example.onlineCourse.domain.entity.Tag;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.TagRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.tag.TagMapper;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor

public class TagService implements ITagService {
  private final TagRepository tagRepository;
  private final TagMapper tagMapper;

  //  TODO: phân trang sau
  @Override
  public Set<TagResponse> getTags() {
    return tagRepository.findAll().stream().map(tag -> tagMapper.toTagResponse(tag)).collect(Collectors.toSet());
  }

  @Override
  public TagResponse getTagById(Long tagId) {
    Tag tag = tagRepository.findById(tagId).orElseThrow(() -> new NotFoundException("Tag not found"));
    return tagMapper.toTagResponse(tag);
  }

  @Transactional
  @Override
  public TagResponse createTag(TagRequest tagRequest) {
    String tagName = tagRequest.getName();
    if (tagName == null || tagName.trim().isEmpty()) {
      throw new NotFoundException("Tag name is empty");
    }
    Tag existingTag = tagRepository.findByName(tagName.trim());
    if (existingTag != null && tagName.trim().equalsIgnoreCase(existingTag.getName())) {
      throw new NotFoundException("Tag name already exists");
    }

    Tag tag = new Tag();
    tag.setName(tagName.trim());
    return tagMapper.toTagResponse(tagRepository.save(tag));
  }

  @Transactional
  @Override
  public TagResponse updateTag(TagRequest tagRequest, Long tagId) {
    Tag tag = tagRepository.findById(tagId).orElseThrow(() -> new NotFoundException("Tag not found"));
    tag.setName(tagRequest.getName());
    return tagMapper.toTagResponse(tagRepository.save(tag));
  }


  @Transactional
  @Override
  public void deleteTag(Long tagId) {
    tagRepository.findById(tagId).ifPresentOrElse(tagRepository::delete, () -> {
      throw new NotFoundException("Tag not found with id: " + tagId);
    });
  }
}

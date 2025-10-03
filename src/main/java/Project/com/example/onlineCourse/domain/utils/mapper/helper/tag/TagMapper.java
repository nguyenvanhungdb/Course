package Project.com.example.onlineCourse.domain.utils.mapper.helper.tag;

import Project.com.example.onlineCourse.application.dto.request.tag.TagRequest;
import Project.com.example.onlineCourse.application.dto.response.TagResponse;
import Project.com.example.onlineCourse.domain.entity.Tag;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = TagMapperHelper.class)
public interface TagMapper {
  Tag toTag(TagRequest tagRequest);

  TagResponse toTagResponse(Tag tag);
}

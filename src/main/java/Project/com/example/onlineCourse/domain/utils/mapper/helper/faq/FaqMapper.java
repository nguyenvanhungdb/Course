package Project.com.example.onlineCourse.domain.utils.mapper.helper.faq;

import Project.com.example.onlineCourse.application.dto.request.faq.FaqRequest;
import Project.com.example.onlineCourse.domain.entity.Course;
import Project.com.example.onlineCourse.domain.entity.CourseFaq;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;


@Mapper(componentModel = "spring", uses = FaqMapperHelper.class)
public interface FaqMapper {
  @Mapping(target = "id", ignore = true)
//  @Mapping(target = "course", ignore = true)
  CourseFaq toFaq(FaqRequest faqRequest);
}

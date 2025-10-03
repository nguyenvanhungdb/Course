package Project.com.example.onlineCourse.domain.utils.mapper.helper.course;

import Project.com.example.onlineCourse.domain.entity.CourseFaq;
import Project.com.example.onlineCourse.domain.entity.CoursesTags;
import Project.com.example.onlineCourse.domain.entity.Section;
import Project.com.example.onlineCourse.domain.entity.UserCourse;
import org.mapstruct.Mapper;
import org.mapstruct.Named;

import java.util.List;
import java.util.stream.Collectors;


@Mapper(componentModel = "spring")
public class CourseMapperHelper {

  @Named("mapTagIds")
  public List<Long> mapTagIds(List<CoursesTags> coursesTags) {
    if (coursesTags == null) return List.of();
    return coursesTags.stream()
            .filter(ct -> ct.getTag() != null && ct.getTag().getId() != null)
            .map(ct -> ct.getTag().getId())
            .distinct() // nếu cần loại trùng
            .toList();
  }

  @Named("mapSectionIds")
  public List<Long> mapSectionIds(List<Section> sections) {
    if (sections == null) return List.of();
    return sections.stream()
            .filter(section -> section.getId() != null)
            .map(Section::getId)
            .distinct()
            .toList();
  }

  @Named("mapCourseFaqIds")
  public List<Long> mapCourseFaqIds(List<CourseFaq> courseFaqs) {
    if (courseFaqs == null) return List.of();
    return courseFaqs.stream()
            .filter(ct -> ct.getCourse() != null && ct.getId() != null)
            .map(ct -> ct.getId())
            .distinct() // nếu cần loại trùng
            .toList();
  }

  @Named("mapUserIds")
  public List<Long> mapUserIds(List<UserCourse> userCourses) {
    if (userCourses == null || userCourses.isEmpty()) return List.of();
    return userCourses.stream()
            .map(userCourse -> userCourse.getUser().getId())
            .collect(Collectors.toList());
  }

}

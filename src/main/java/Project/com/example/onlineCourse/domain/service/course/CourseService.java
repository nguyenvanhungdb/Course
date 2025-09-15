package Project.com.example.onlineCourse.domain.service.course;

import Project.com.example.onlineCourse.application.dto.response.CourseResponse;
import Project.com.example.onlineCourse.domain.entity.Author;
import Project.com.example.onlineCourse.domain.entity.Course;
import Project.com.example.onlineCourse.domain.entity.CoursesAuthors;
import Project.com.example.onlineCourse.domain.repository.CourseRepository;
import Project.com.example.onlineCourse.application.dto.request.course.CourseRequest;
import Project.com.example.onlineCourse.domain.entity.*;
import Project.com.example.onlineCourse.domain.repository.*;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.course.CourseMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class CourseService implements ICourseService {
  private final CourseRepository courseRepository;
  private final UserRepository userRepository;
  private final AuthorRepository authorRepository;
  private final CoursesAuthorsRepository coursesAuthorsRepository;
  private final CourseLevelRepository courseLevelRepository;
  private final CourseMapper courseMapper;
  private final CourseTypeRepository courseTypeRepository;
  private final CoursesTagsRepository coursesTagsRepository;
  private final TagRepository tagRepository;

  //  thêm transactional để quản lý việc lỗi ở bất cứ step nào sẽ rollback data ở DB
  @Transactional
  @Override
  public Course create(CourseRequest courseRequest) {
    Course course = courseMapper.toCourse(courseRequest);

    // 1. kiểm tra course type
    if (courseRequest.getCourseTypeId() != null) {
      CourseType courseType = courseTypeRepository.findById(courseRequest.getCourseTypeId())
          .orElseThrow(() -> new NotFoundException("CourseType not found"));
      course.setCourseType(courseType);
    }

    // 2. kiểm tra course level
    if (courseRequest.getCourseLevelId() != null) {
      CourseLevel courseLevel = courseLevelRepository.findById(courseRequest.getCourseLevelId()).orElseThrow(() -> new NotFoundException("CourseLevel not found"));
      course.setCourseLevel(courseLevel);
    }

    // 4.   tạo data vào trong bảng trung gian CoursesAuthors
    if (courseRequest.getAuthorIds() != null) {
      List<Author> authors = authorRepository.findAllById(courseRequest.getAuthorIds());
      List<CoursesAuthors> coursesAuthors = authors.stream().map(author -> {
            CoursesAuthors ca = new CoursesAuthors();
            ca.setAuthor(author);
            ca.setCourse(course);
            return ca;
          })
          .collect(Collectors.toList());

      course.setCoursesAuthors(coursesAuthors);
    }

    // 5. Tạo data vào trong bảng trung gian CoursesTags
    if (courseRequest.getTagIds() == null || courseRequest.getTagIds().isEmpty()) {
      throw new NotFoundException("AuthorIds not found or not empty");
    } else {
      List<Tag> tags = tagRepository.findAllById(courseRequest.getTagIds());
      List<CoursesTags> coursesTags = tags.stream().map(tag -> {
        CoursesTags ct = new CoursesTags();
        ct.setCourse(course);
        ct.setTag(tag);
        return ct;
      }).collect(Collectors.toList());

      course.setCoursesTags(coursesTags);
    }


    // Mapping những trường còn lại...
    course.setName(courseRequest.getName());
    course.setDescription(courseRequest.getDescription());
    course.setIsSequential(courseRequest.getIsSequential());

    return courseRepository.save(course);
  }

  @Override
  @Transactional
  public void deleteById(Long id) {
    courseRepository.findById(id).ifPresentOrElse(courseRepository::delete, () -> {
      throw new NotFoundException("Course not found with id: " + id);
    });
  }

  @Override
  public Course updateById(Long id, CourseRequest courseRequest) {
    Course course = courseRepository.findById(id).orElseThrow(() -> new NotFoundException("Course not found by id:" + id));
    course.setName(courseRequest.getName());
    return courseRepository.save(course);
  }


  @Override
  public List<Course> getAllCourse() {
    return courseRepository.findAll();
  }

//    @Override
//    public List<Course> getByUserId(Long id) {
//        User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("Not found user with id: " + id));
//        return courseRepository.findByUser(user);
//    }

//    @Override
//    public List<Course> getByUsername(String name) {
//        User user = userRepository.findByName(name)
//                .orElseThrow(() -> new NotFoundException("Not found user with name: " + name));
//        List<Course> courses = courseRepository.findByUser(user);
//        if (courses.isEmpty()){
//            throw new NotFoundException("Not found course with user name: " + name);
//        }
//        return courses;
//    }

  @Override
  public CourseResponse getCourseById(Long id) {
    Course course = courseRepository.findById(id).orElseThrow(() -> new RuntimeException("Course not found"));
    return courseMapper.toCourseResponse(course);
  }

  @Override
  public CourseResponse createCourse(CourseRequest request) {
    Course course = courseMapper.toCourse(request);
    course.setCreatedAt(LocalDateTime.now());
    course.setUpdatedAt(LocalDateTime.now());

    Author author = new Author();
    CoursesAuthors ca = new CoursesAuthors();
    ca.setCourse(course);
    ca.setAuthor(author);
    return courseMapper.toCourseResponse(courseRepository.save(course));
  }

  @Override
  public CourseResponse updateCourse(Long id, CourseRequest request) {
    Course course = courseRepository.findById(id).orElseThrow(() -> new RuntimeException("Course not found"));
    Author author = new Author();
    CoursesAuthors ca = new CoursesAuthors();
    ca.setCourse(course);
    ca.setAuthor(author);
    courseMapper.updateCourseFromRequest(request, course);
    return courseMapper.toCourseResponse(courseRepository.save(course));
  }

  @Override
  public void deleteCourse(Long id) {
    Course course = courseRepository.findById(id).orElseThrow(() -> new RuntimeException("Course not found"));
    courseRepository.delete(course);
  }

  @Override
  public List<CourseResponse> getCourseByName(String name) {
    List<Course> courses = courseRepository.findByNameContainingIgnoreCase(name);
    return courseMapper.toCourseResponseList(courses);
  }

  @Override
  public List<CourseResponse> getAllCourses() {
    List<Course> courses = courseRepository.findAll();
    return courseMapper.toCourseResponseList(courses);
  }
}

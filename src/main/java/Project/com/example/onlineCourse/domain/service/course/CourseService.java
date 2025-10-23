package Project.com.example.onlineCourse.domain.service.course;

import Project.com.example.onlineCourse.application.dto.request.course.CourseRequest;
import Project.com.example.onlineCourse.application.dto.request.course.RegisterCourseRequest;
import Project.com.example.onlineCourse.application.dto.request.email.EmailDto;
import Project.com.example.onlineCourse.application.dto.response.CourseResponse;
import Project.com.example.onlineCourse.domain.entity.*;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.*;
import Project.com.example.onlineCourse.domain.service.email.EmailService;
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
  private final UserCourseRepository userCourseRepository;
  private final EmailService emailService;

  //  thêm transactional để quản lý việc lỗi ở bất cứ step nào sẽ rollback data ở DB
  @Transactional
  @Override
  public Course create(CourseRequest courseRequest) {
    Course course = courseMapper.toCourse(courseRequest);

    // create course rating
    CourseRating courseRating = new CourseRating();
    courseRating.setCourse(course);
    course.setCourseRating(courseRating);

    // 1. kiểm tra course type
//    if (courseRequest.getCourseTypeId() != null) {
//      CourseType courseType = courseTypeRepository.findById(courseRequest.getCourseTypeId())
//              .orElseThrow(() -> new NotFoundException("CourseType not found"));
//      course.setCourseType(courseType);
//    }

    // 2. kiểm tra course level
//    if (courseRequest.getCourseLevelId() != null) {
//      CourseLevel courseLevel = courseLevelRepository.findById(courseRequest.getCourseLevelId()).orElseThrow(() -> new NotFoundException("CourseLevel not found"));
//      course.setCourseLevel(courseLevel);
//    }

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
    course.setCreatedAt(LocalDateTime.now());
    course.setUpdatedAt(LocalDateTime.now());
    if (courseRequest.getAuthorIds() == null || courseRequest.getAuthorIds().isEmpty()) {
      throw new NotFoundException("AuthorIds not found or not empty");
    }
    course.setCreatedBy(courseRequest.getCreateBy());
    course.setUpdatedBy(courseRequest.getCreateBy());

    List<UserCourse> users = course.getUserCourses();
    int totalLearners = (users == null) ? 0 : course.getUserCourses().size();
    course.setTotalLearners((long) totalLearners);

    int totalSection = (course.getSections() == null) ? 0 : course.getSections().size();
    course.setTotalSection(totalSection);

    // 5. Tạo data vào trong bảng trung gian CoursesTags
//    if (courseRequest.get getTagIds() == null || courseRequest.getTagIds().isEmpty()) {
//      throw new NotFoundException("AuthorIds not found or not empty");
//    } else {
//      List<Tag> tags = tagRepository.findAllById(courseRequest.getTagIds());
//      List<CoursesTags> coursesTags = tags.stream().map(tag -> {
//        CoursesTags ct = new CoursesTags();
//        ct.setCourse(course);
//        ct.setTag(tag);
//        return ct;
//      }).collect(Collectors.toList());
//
//      course.setCoursesTags(coursesTags);
//    }


    // Mapping những trường còn lại...
    course.setName(courseRequest.getName());
    course.setDescription(courseRequest.getDescription());
    course.setIsSequential(courseRequest.getIsSequential());

    // notify throught email authors
    Author author = authorRepository.findById(courseRequest.getAuthorIds().get(0))
            .orElseThrow(() -> new NotFoundException("Author not found with id: " + courseRequest.getAuthorIds().get(0)));
    User user = author.getUser();
    String to = user.getEmail();
    String subject = "New Course Created: " + course.getName();
    String body = "A new course has been created with the following details:\n\n" +
            "Course Name: " + course.getName() + "\n" +
            "Description: " + course.getDescription() + "\n" +
            "Created At: " + course.getCreatedAt() + "\n\n" +
            "Thank you for being a valued author on our platform.";
    EmailDto dto = new EmailDto(to, subject, body);
    emailService.sendMail(dto);

    return courseRepository.save(course);
  }

  @Transactional
  @Override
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
    Course course = courseRepository.findById(id).orElseThrow(() -> new NotFoundException("Course not found"));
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

  @Override
  public void registerCourse(RegisterCourseRequest request) {
    User user = userRepository.findById(request.getUserId())
            .orElseThrow(() -> new NotFoundException("User not found with id: " + request.getUserId()));
    Course course = courseRepository.findById(request.getCourseId())
            .orElseThrow(() -> new NotFoundException("Course not found with id: " + request.getCourseId()));
    UserCourse userCourse = new UserCourse();
    userCourse.setCourse(course);
    userCourse.setUser(user);
    userCourse.setEnrolledAt(LocalDateTime.now());
    userCourseRepository.save(userCourse);

    long totalLearners = course.getUserCourses() == null ? 0 : course.getUserCourses().size();
    course.setTotalLearners(totalLearners);
    courseRepository.save(course);
  }
}

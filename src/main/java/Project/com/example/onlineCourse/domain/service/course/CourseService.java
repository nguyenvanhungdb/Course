package Project.com.example.onlineCourse.domain.service.course;

import Project.com.example.onlineCourse.application.dto.request.course.CourseRequest;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.entity.Course;
import Project.com.example.onlineCourse.domain.repository.AuthorRepository;
import Project.com.example.onlineCourse.domain.repository.CourseRepository;
import Project.com.example.onlineCourse.domain.repository.UserRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.CourseMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService implements ICourseService {
     final CourseRepository courseRepository;
     final UserRepository userRepository;
     final AuthorRepository authorRepository;
     private final CourseMapper courseMapper;

    @Override
    public Course create(CourseRequest courseRequest) {
        Course course = courseMapper.toCourse(courseRequest);
        return courseRepository.save(course);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        courseRepository.findById(id).ifPresentOrElse(courseRepository :: delete, () ->{
            throw new NotFoundException("Course not found with id: " + id);
        });
    }

    @Override
    public Course updateById(Long id, CourseRequest courseRequest) {
        Course course = courseRepository.findById(id).orElseThrow(() -> new RuntimeException("Course not found by id:"+ id));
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
    public Course getByCourseId(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Not found course with id: " + id));
    }

    @Override
    public List<Course> getCourseByCourseName(String name) {
        return courseRepository.findByNameContainingIgnoreCase(name);
    }

    @Override
    public List<Course> getByIdOrName(Long id, String name) {
        if(id != null && name != null){
            return courseRepository.findByIdOrNameContainingIgnoreCase(id,name);
        }else if(id != null){
            return courseRepository.findById(id).map(List::of).orElse(List.of());
        }else if(name != null){
            return courseRepository.findByNameContainingIgnoreCase(name);
        }else{
            return List.of();
        }
    }

    @Override
    public List<Course> getCourseByCourseDescription(String description) {
        return courseRepository.findByDescriptionContainingIgnoreCase(description);
    }

    @Override
    public List<Course> getCourseByCourseType(String courseType) {
        return courseRepository.findByCourseTypeContainingIgnoreCase(courseType);
    }

    @Override
    public List<Course> getCourseByCourseRating(Double averageRating) {
        double minRating = Math.floor(averageRating);
        double maxRating = minRating + 1;
        if(maxRating > 5) maxRating = 5;
        return courseRepository.findByAverageRatingBetween(averageRating, maxRating);
    }

    @Override
    public List<Course> getCourseByAuthorId(Long id) {
        return courseRepository.findByAuthors_Id(id);
    }

    @Override
    public List<Course> getCourseByAuthorName(String name) {
        return courseRepository.findByAuthors_Name(name);
    }

    @Override
    public List<Course> findCourseByAuthorsIdOrNameContainingIgnoreCase(Long id, String name) {
        if (id != null) {
            return courseRepository.findByAuthors_Id(id);
        }
        if (name != null) {
            return courseRepository.findByAuthors_Name(name);
        }
        return List.of();
    }

    @Override
    public List<Course> getCourseByTagName(String name) {
        return courseRepository.findByTags_Name(name);
    }

    @Override
    public Course updateCourseAllVariablesById(Long id, Course courseUpdate) {
        Course course = courseRepository.findById(id).orElseThrow(() -> new NotFoundException("Not found course with id: " + id));
        course.setName(courseUpdate.getName());
        course.setDescription(courseUpdate.getDescription());
        course.setCourseType(courseUpdate.getCourseType());
        course.setDuration(courseUpdate.getDuration());
        course.setCopyright(courseUpdate.getCopyright());
        course.setIsSequential(courseUpdate.getIsSequential());
        course.setSortIndex(courseUpdate.getSortIndex());
        course.setPublished(courseUpdate.getPublished());
        course.setActive(courseUpdate.getActive());
        course.setCreatedAt(courseUpdate.getCreatedAt());
        course.setUpdatedAt(courseUpdate.getUpdatedAt());
        course.setCreatedBy(courseUpdate.getCreatedBy());
        course.setUpdatedBy(courseUpdate.getUpdatedBy());
        course.setTotalRating(courseUpdate.getTotalRating());
        course.setTotalRating5(courseUpdate.getTotalRating5());
        course.setTotalRating4(courseUpdate.getTotalRating4());
        course.setTotalRating3(courseUpdate.getTotalRating3());
        course.setTotalRating2(courseUpdate.getTotalRating2());
        course.setTotalRating1(courseUpdate.getTotalRating1());
        course.setAverageRating(courseUpdate.getAverageRating());
        course.setTotalLearners(courseUpdate.getTotalLearners());
        course.setTotalSection(courseUpdate.getTotalSection());
        course.setCountFelling1(courseUpdate.getCountFelling1());
        course.setCountFelling2(courseUpdate.getCountFelling2());
        course.setCountFelling3(courseUpdate.getCountFelling3());
        course.setCountFelling4(courseUpdate.getCountFelling4());
        course.setCourseRatings(courseUpdate.getCourseRatings());
        return courseRepository.save(course);
    }


    @Override
    public List<Course> getCourseByPackageName(String name) {
        return List.of();
    }

    @Override
    public Course getCourseByPackageId(Long id) {
        return null;
    }

    @Override
    public List<Course> getCourseByPackageNameAndPackageId(String name, String id) {
        return List.of();
    }

    @Override
    public List<Course> getCourseByTime(Long createdAt) {
        return List.of();
    }
}

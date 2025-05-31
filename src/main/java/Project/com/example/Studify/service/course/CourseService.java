package Project.com.example.Studify.service.course;

import Project.com.example.Studify.exceptions.NotFoundException;
import Project.com.example.Studify.model.Author;
import Project.com.example.Studify.model.Course;
import Project.com.example.Studify.model.User;
import Project.com.example.Studify.repository.AuthorRepository;
import Project.com.example.Studify.repository.CourseRepository;
import Project.com.example.Studify.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService implements ICourseService {
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;
    private final AuthorRepository authorRepository;
//    private final AuthorRepository authorRepository;

    @Override
    public Course create(Course req) {
        Course course = new Course();
        course.setName(req.getName());
        course.setDescription(req.getDescription());
        course.setPublished(req.getPublished());
        course.setCreatedBy(req.getCreatedBy());
        course.setAuthors(req.getAuthors());
        course.setAPackage(req.getAPackage());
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
    public Course updateById(Long id, Course req) {
        Course course = courseRepository.findById(id).orElseThrow(() -> new RuntimeException("Course not found by id:"+ id));
        course.setName(req.getName());
        course.setDescription(req.getDescription());
        course.setCourseType(req.getCourseType());
        course.setDuration(req.getDuration());
        course.setCopyright(req.getCopyright());
        course.setIsSequential(req.getIsSequential());
        course.setSortIndex(req.getSortIndex());
        course.setPublished(req.getPublished());
        course.setActive(req.getActive());
        course.setUpdatedAt(LocalDateTime.now());
        course.setCreatedBy(req.getCreatedBy());
        course.setUpdatedBy(req.getUpdatedBy());
        course.setTotalRating(req.getTotalRating());
        course.setTotalRating5(req.getTotalRating5());
        course.setTotalRating4(req.getTotalRating4());
        course.setTotalRating3(req.getTotalRating3());
        course.setTotalRating2(req.getTotalRating2());
        course.setTotalRating1(req.getTotalRating1());
        course.setAverageRating(req.getAverageRating());
        course.setTotalLearners(req.getTotalLearners());
        course.setTotalSection(req.getTotalSection());
        course.setCountFelling1(req.getCountFelling1());
        course.setCountFelling2(req.getCountFelling2());
        course.setCountFelling3(req.getCountFelling3());
        course.setCountFelling4(req.getCountFelling4());
        return courseRepository.save(course);
    }


    @Override
    public List<Course> getAllCourse() {
        return courseRepository.findAll();
    }

    @Override
    public List<Course> getByUserId(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("Not found user with id: " + id));
        return courseRepository.findByUser(user);
    }

    @Override
    public List<Course> getByUsername(String name) {
        User user = userRepository.findByName(name)
                .orElseThrow(() -> new NotFoundException("Not found user with name: " + name));
        List<Course> courses = courseRepository.findByUser(user);
        if (courses.isEmpty()){
            throw new NotFoundException("Not found course with user name: " + name);
        }
        return courses;
    }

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
//        Author author = authorRepository.findById(id)
//                .orElseThrow(() -> new NotFoundException("Not found author with id: " + id));
        return courseRepository.findByAuthors_Id(id);
    }

    @Override
    public List<Course> getCourseByAuthorName(String name) {
        return courseRepository.findByAuthors_Name(name);
    }

    @Override
    public List<Course> getCourseByAuthorIdAndAuthorName(Long id, String name) {
        return List.of();
    }

    @Override
    public Course getCourseByTagId(Long id) {
        return null;
    }

    @Override
    public List<Course> getCourseByTagName(String name) {
        return List.of();
    }

    @Override
    public List<Course> getCourseByTagIdAndTagName(Long id, String name) {
        return List.of();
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

package StudentRegApp.July30.service;

import StudentRegApp.July30.entity.Course;
import StudentRegApp.July30.entity.Student;
import StudentRegApp.July30.repo.CourseRepo;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CourseService {
    
    private CourseRepo courseRepo;
    
    public CourseService(CourseRepo courseRepo) {
        this.courseRepo = courseRepo;
    }
    
    /// logic
    /// getting all courses
    public List<Course> findAll() {
        return courseRepo.findAll();
    }
/// creating course
    public Course create(Course course) {
        if (course==null) {
            throw new IllegalArgumentException("Course cannot be null");
        } else if (course.getCourseName() == null || course.getCourseName().isBlank()) {
            throw  new RuntimeException("Course name cannot be null");
        }
        course.setCreationDate(new Date());
        course.setUpdateDate(new Date());
        return courseRepo.save(course);
    }
/// updating course Name
    public Course update(Course course) {
        if (course==null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        Optional<Course> coursebyId = courseRepo.findById(course.getId());
        if (coursebyId.isPresent()) {
            Course course1 = coursebyId.get();
            course1.setCourseName(course.getCourseName());
            /// updating date as well
            course1.setUpdateDate(new Date());
            return courseRepo.save(course1);
        }
        else  {
            throw  new RuntimeException("Course not found");
        }
    }

/// getting course by id
    public Course findById(UUID id) {
        return courseRepo.findById(UUID.randomUUID()).orElseThrow( () -> new RuntimeException("Course not found"));
    }
/// deleting course by id
    public Course deleteById(UUID id) {
        Course Course = findById(id);
        courseRepo.deleteById(id);
        return Course;

    }
}

package StudentRegApp.July30.service;

import StudentRegApp.July30.entity.Course;
import StudentRegApp.July30.entity.Student;
import StudentRegApp.July30.repo.CourseRepo;
import StudentRegApp.July30.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private CourseService courseService;

    private final StudentRepo studentRepo;


    public StudentService(StudentRepo studentRepo, CourseService courseService) {
        this.studentRepo = studentRepo;
        this.courseService = courseService;
    }
    /// create student
    public Student create(Student student) {
        ///logic
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        } else if (student.getFirstName() == null || student.getFirstName().isBlank() || student.getLastName() == null) {
            throw new RuntimeException("Student first and last name cannot be null");
        }///updating logic
        /// set timestamps
        student.setCreateDate(Instant.now());
        student.setUpdateDate(Instant.now());


///  Handle the courses (if any)
        List<Course> savedCourses = new ArrayList<>();
        if (student.getCourse().size()!=0) {
            for (Course c : student.getCourse()) {
                Course course1 = courseService.create(c);
                savedCourses.add(course1);
            }
        }
        student.setCourse(savedCourses);
///  Save the student first (courses are ignored because cascade = DETACH)
        Student student1 = studentRepo.save(student);
        for (Course c1 : student.getCourse()) {
            c1.setStudent(student);
            courseService.update(c1);
        }
        return student1;

    }

    /// update student [only existing student ]
    public Student update(Student student) {
        if (student==null || student.getId()==null) {
            throw new IllegalArgumentException("Student or id cannot be null");
        }
        /// first search student in database
        Optional<Student> studentOptional = studentRepo.findById(student.getId());
        if (studentOptional.isPresent()) {
            Student student1 = studentOptional.get();
            student1.setEmail(student.getEmail());
            /// updating date
            student1.setUpdateDate(Instant.now());
            return studentRepo.save(student1);
        }
        else {
            throw  new RuntimeException("Student with id " + student.getId() + " not found");
        }
    }
    /// find all method
    public List<Student> findAll() {
        return studentRepo.findAll();
    }

    /// delete method
    public Student deleteById(Long id) {
        Student student = findById(id);
        studentRepo.deleteById(id);
        return student;
    }

    /// findByID method
    public Student findById(Long id) {
        return studentRepo.findById(id).orElseThrow( () -> new RuntimeException("Student with id " + id + " not found"));
    }
}

package StudentRegApp.July30.service;

import StudentRegApp.July30.entity.Student;
import StudentRegApp.July30.repo.StudentRepo;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {


    private final StudentRepo studentRepo;

    public StudentService(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }
    /// create student
    public Student create(Student student) {
        ///logic
        if (student==null) {
            throw new IllegalArgumentException("Student cannot be null");
        } else if (student.getFirstName() == null || student.getFirstName().isBlank() || student.getLastName() ==  null) {
            throw  new RuntimeException("Student first and last name cannot be null");
        }
        student.setCreateDate(Instant.now());
        return studentRepo.save(student);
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

    public Student findById(Long id) {
        return studentRepo.findById(id).orElseThrow( () -> new RuntimeException("Student with id " + id + " not found"));
    }
}

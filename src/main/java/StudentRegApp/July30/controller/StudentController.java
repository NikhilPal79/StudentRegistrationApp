package StudentRegApp.July30.controller;

import StudentRegApp.July30.entity.Student;
import StudentRegApp.July30.repo.StudentRepo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {

    private final StudentRepo studentRepo;

    public StudentController(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    /// adding method
    @PostMapping("/student")
    public Student createStudent(@RequestBody Student student) {
        return studentRepo.save(student);
    }

    @GetMapping("/student")
    public List<Student> getAll() {
        return studentRepo.findAll();
    }
}

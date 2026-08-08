package StudentRegApp.July30.controller;

import StudentRegApp.July30.entity.Student;
import StudentRegApp.July30.repo.StudentRepo;
import StudentRegApp.July30.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    private final StudentService studentService;

    public StudentController( StudentService studentService) {
        this.studentService = studentService;
    }

    /// adding methods

    @GetMapping("/student")
    public List<Student> getAll() {
        return studentService.findAll();
    }

    @PostMapping("/student")
    public Student createStudent(@RequestBody Student student) {
        return studentService.create(student);
    }


    @PutMapping("/student")
    public Student updateStudent(@RequestBody Student student) {
        return studentService.update(student);
    }

    @GetMapping("/student/{id}")
    public Student getById(@PathVariable Long id){
        return studentService.findById(id);
    }

    @DeleteMapping("/student/{id}")
    public Student deleteById(@PathVariable Long id){
        return studentService.deleteById(id);
    }
}

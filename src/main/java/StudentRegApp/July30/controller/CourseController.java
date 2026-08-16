package StudentRegApp.July30.controller;

import StudentRegApp.July30.entity.Course;
import StudentRegApp.July30.service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    /// Adding method
    @GetMapping("/course")
    private List<Course> getAll(){
        return courseService.findAll();
    }

    @PostMapping("/course")
    private Course createCourse(@RequestBody Course course){
        return courseService.create(course);
    }

    @PutMapping("/course")
    private Course updateCourse(@RequestBody Course course){
        return courseService.update(course);
    }

    @GetMapping("/course/{id}")
    private Course getById(@PathVariable UUID id){
        return courseService.findById(id);
    }

    @DeleteMapping("/course/{id}")
    private Course deleteById(@PathVariable UUID id){
        return courseService.deleteById(id);
    }

    @GetMapping("/price")
    public ResponseEntity<Map<String, String>> getCourseData(@RequestHeader(value = "X-Market",required = true,defaultValue = "CA") String countryHeader) {
        ResponseEntity.BodyBuilder builder = ResponseEntity.status(200);
        switch (countryHeader) {
            case "US":
                return builder.header("Market", "United States").body(Collections.singletonMap("price", "US 199"));
            case "IN":
                return builder.header("Market", "India").body(Collections.singletonMap("price", "INR 1099"));
            default:
                return builder.header("Market", "Canada").body(Collections.singletonMap("price", "CA 180"));
        }
    }
}

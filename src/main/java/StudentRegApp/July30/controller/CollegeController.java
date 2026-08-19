package StudentRegApp.July30.controller;

import StudentRegApp.July30.entity.College;
import StudentRegApp.July30.repo.CollegeRepo;
import StudentRegApp.July30.service.CollegeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CollegeController {

    private final CollegeService collegeService;

    public CollegeController(CollegeService collegeService) {
        this.collegeService = collegeService;
    }
    @GetMapping("/college")
    public List<College> getAllCollege() {
        return collegeService.findAll();
    }
    @PostMapping("/college")
    public College createCollege(@RequestBody College college) {
        return collegeService.createCollege(college);
    }
    @PutMapping("/college")
    public College updateCollege(@RequestBody College college) {
        return collegeService.update(college);
    }
    @GetMapping("/college/{id}")
    public College findCollegeById(@PathVariable Long id) {
        return collegeService.findById(id);
    }
    @DeleteMapping("/college/{id}")
    public College deleteCollege(@PathVariable Long id) {
        return collegeService.delete(id);
    }




}

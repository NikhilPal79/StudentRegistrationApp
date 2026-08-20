package StudentRegApp.July30.controller;

import StudentRegApp.July30.entity.College;
import StudentRegApp.July30.repo.CollegeRepo;
import StudentRegApp.July30.service.CollegeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;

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

    /// Response Entity for customized Header

    @GetMapping("/college/price")
    public ResponseEntity<Map<String, Integer>> getCollegeData(@RequestHeader(value = "College-Market",required = true,defaultValue = "Ca") String countryHeader) {
        ResponseEntity.BodyBuilder builder = ResponseEntity.status(200);
        switch (countryHeader){
            case "India":
                return builder.header("Market","Indian").body(Collections.singletonMap("Fees",18000));
            case  "US":
                return builder.header("Market","Usa").body(Collections.singletonMap("Fees",10000));
            default :
                return builder.header("Market","Canada").body(Collections.singletonMap("Fees",8000));
        }
    }
}
/// value = "College-Market" --- incoming request header
/// "Market" ---- outgoing response header

package StudentRegApp.July30.service;

import StudentRegApp.July30.entity.College;
import StudentRegApp.July30.repo.CollegeRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CollegeService {

    private CollegeRepo collegeRepo;

    public CollegeService(CollegeRepo collegeRepo) {
        this.collegeRepo = collegeRepo;
    }

    /// adding method
    public List<College> findAll() {
        return collegeRepo.findAll();
    }

    public College createCollege(College college) {
        /// logic
        if (college.getCollegeName() == null || college.getCollegeLocation() == null) {
            throw new IllegalArgumentException("College name or location can not be null");
        }
        return collegeRepo.save(college);

    }

    public College update(College college) {
        if (college == null){
            throw new IllegalArgumentException("College can not be null");
        }
        Optional<College> collegeRepoById = collegeRepo.findById(college.getCollegeId());
        if (collegeRepoById.isPresent()) {
            College college1 = collegeRepoById.get();
            college1.setCollegeName(college.getCollegeName());
            return collegeRepo.save(college1);
        }else {
            throw  new RuntimeException("College with id " + college.getCollegeId() + " not found");
        }
    }

    public College findById(Long id) {
        return collegeRepo.findById(id).orElseThrow(() -> new RuntimeException("College with id " + id + " not found"));
    }

    public College delete(Long id) {
        College id1 = findById(id);
        collegeRepo.deleteById(id);
        return id1;
    }
}

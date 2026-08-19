package StudentRegApp.July30.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class College {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long collegeId;
    private String collegeName;
    private String collegeLocation;

}

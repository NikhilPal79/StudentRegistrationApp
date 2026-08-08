package StudentRegApp.July30.entity;

import jakarta.persistence.*;

import lombok.Data;

import java.util.Date;
import java.util.UUID;

@Entity
@Data
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(unique = true)
    private String courseName;
    private String description;
    private Date creationDate;
    private Date updateDate;

}

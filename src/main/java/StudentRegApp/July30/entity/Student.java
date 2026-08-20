package StudentRegApp.July30.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;
import java.util.List;

@Entity
@Data
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO) ///
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    @JsonFormat(shape = JsonFormat.Shape.STRING,pattern = "yyyy-MM-dd HH:mm:ss",timezone = "UTC")
    private Instant createDate;
    @JsonFormat(shape = JsonFormat.Shape.STRING,pattern = "yyyy-MM-dd HH:mm:ss",timezone = "UTC")
    private Instant updateDate; ///localDate time

    @OneToOne(cascade = CascadeType.ALL) /// CASCADE = creating/delete/update student and address same time
    private Address address;

    @OneToMany(mappedBy = "student",cascade = CascadeType.REMOVE)
    private List<Course> course;

    @ManyToMany(cascade = CascadeType.DETACH)
    private List<College> colleges;

    /*
    CascadeType
    1. ALL []
    2. PERSIST [SAVE CHILD AND PARENT BOTH @SAME TIME ]
    3. MERGE [UPDATE CHILD AND PARENT BOTH @SAME TIME ]
    4. REMOVE [DELETE CHILD AND PARENT BOTH @SAME TIME ]
    5. REFRESH []
    6. DETACH [DETECH CHILD FROM PARENT ]
    *  /
     */



}

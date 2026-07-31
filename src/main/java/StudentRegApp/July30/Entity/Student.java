package StudentRegApp.July30.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Student {

    @Id
    @GeneratedValue()
    private Long id1;
    private int id;
    private String firstName;
    private String lastName;
    private String email;

    // private Course course;

}

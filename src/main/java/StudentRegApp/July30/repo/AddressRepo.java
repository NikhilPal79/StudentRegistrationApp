package StudentRegApp.July30.repo;

import StudentRegApp.July30.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface AddressRepo extends JpaRepository<Address, Long> {
}

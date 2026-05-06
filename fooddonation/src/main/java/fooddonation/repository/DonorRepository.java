package fooddonation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import fooddonation.models.Donor;

public interface DonorRepository extends JpaRepository<Donor, Long> {
    Donor findByPhone(String phone); 
}

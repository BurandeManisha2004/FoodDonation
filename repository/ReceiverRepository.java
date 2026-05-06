package fooddonation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import fooddonation.models.Receiver;

public interface ReceiverRepository extends JpaRepository<Receiver, Long> {

    // login साठी phone number ने receiver शोधण्यासाठी
    Receiver findByPhone(String phone);
}

package fooddonation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import fooddonation.models.Notification;
import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByReceiverIdOrderByCreatedAtDesc(Long receiverId);
}

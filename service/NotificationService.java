package fooddonation.service;

import org.springframework.stereotype.Service;
import java.util.List;
import fooddonation.models.Notification;
import fooddonation.repository.NotificationRepository;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    public List<Notification> getForReceiver(Long receiverId) {
        return notificationRepository.findByReceiverIdOrderByCreatedAtDesc(receiverId);
    }

    public Notification markRead(Long id) {
        Notification n = notificationRepository.findById(id).orElse(null);
        if (n != null) {
            n.setStatus("read");
            notificationRepository.save(n);
        }
        return n;
    }
}

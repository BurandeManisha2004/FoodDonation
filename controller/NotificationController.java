package fooddonation.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import fooddonation.models.Notification;
import fooddonation.service.NotificationService;

@RestController
@RequestMapping("/notifications")
@CrossOrigin
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @GetMapping("/receiver/{receiverId}")
    public List<Notification> getForReceiver(@PathVariable Long receiverId) {
        return notificationService.getForReceiver(receiverId);
    }

    @PostMapping("/read/{id}")
    public Notification markRead(@PathVariable Long id) {
        return notificationService.markRead(id);
    }
}

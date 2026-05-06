package fooddonation.service;

import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import fooddonation.models.Food;
import fooddonation.models.Receiver;
import fooddonation.models.Notification;
import fooddonation.repository.FoodRepository;
import fooddonation.repository.ReceiverRepository;
import fooddonation.repository.NotificationRepository;

@Service
public class FoodService {

    private final FoodRepository foodRepository;
    private final ReceiverRepository receiverRepository;
    private final NotificationRepository notificationRepository;

    public FoodService(FoodRepository foodRepository,
                       ReceiverRepository receiverRepository,
                       NotificationRepository notificationRepository) {
        this.foodRepository = foodRepository;
        this.receiverRepository = receiverRepository;
        this.notificationRepository = notificationRepository;
    }

    // Add new food
    public Food addFood(Food food) {
        if (food.getStatus() == null) food.setStatus("Available");

        if (food.getExpiryTime() == null || food.getExpiryTime().isEmpty()) {
            food.setExpiryTime(LocalDateTime.now().plusDays(1).toString());
        } else {
            try {
                LocalDateTime.parse(food.getExpiryTime());
            } catch (Exception e) {
                food.setExpiryTime(LocalDateTime.now().plusDays(1).toString());
            }
        }

        Food saved = foodRepository.save(food);

        // Notify all receivers
        List<Receiver> receivers = receiverRepository.findAll();
        String msg = "New food available: " + saved.getFoodName() + " (" + saved.getQuantity() + ") at " + saved.getCity();
        for (Receiver r : receivers) {
            Notification n = new Notification(r.getId(), saved.getId(), msg);
            notificationRepository.save(n);
        }

        return saved;
    }

    // Get all foods (update expired first)
    public List<Food> getAllFoods() {
        updateExpiredFoods();
        return foodRepository.findAll();
    }

    public Food getFoodById(Long id) {
        return foodRepository.findById(id).orElse(null);
    }

    public void deleteFood(Long id) {
        foodRepository.deleteById(id);
    }

    public Food requestFood(Long foodId, Long receiverId) {
        Food f = foodRepository.findById(foodId).orElse(null);
        if (f == null || f.getStatus().equals("Expired") || f.getStatus().equals("Requested")) return null;

        f.setStatus("Requested");
        foodRepository.save(f);

        String msg = "You requested: " + f.getFoodName() + ". Please wait for donor contact.";
        Notification n = new Notification(receiverId, foodId, msg);
        notificationRepository.save(n);

        return f;
    }

    // Mark food as received
    public Food markFoodReceived(Long foodId, Long receiverId) {
        Food f = foodRepository.findById(foodId).orElse(null);
        if (f != null && f.getStatus().equals("Requested")) {
            f.setStatus("Delivered");
            foodRepository.save(f);

            // Notify donor
            if (f.getDonorId() != null) {
                String msg = "Your food " + f.getFoodName() + " has been received by the receiver.";
                Notification n = new Notification(f.getDonorId(), foodId, msg);
                notificationRepository.save(n);
            }
        }
        return f;
    }

    // Update expired foods
    public void updateExpiredFoods() {
        List<Food> allFoods = foodRepository.findAll();
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ISO_DATE_TIME;

        for (Food f : allFoods) {
            if (f.getExpiryTime() != null
                    && !f.getStatus().equals("Requested")
                    && !f.getStatus().equals("Delivered")) {
                try {
                    LocalDateTime expiry = LocalDateTime.parse(f.getExpiryTime(), formatter);
                    if (expiry.isBefore(now)) {
                        f.setStatus("Expired");
                        foodRepository.save(f);
                    }
                } catch (Exception e) {
                    f.setStatus("Expired");
                    foodRepository.save(f);
                }
            }
        }
    }
}

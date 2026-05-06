package fooddonation.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Food {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long donorId;
    private String foodName;
    private String quantity;
    private String city;
    private String expiryTime;   // ISO datetime string
    private String status;       // Available / Requested / Delivered / Expired
    private String extraInfo;

    private LocalDateTime createdAt;

    public Food() {
        this.createdAt = LocalDateTime.now();
        this.status = "Available";
    }

    public Food(Long donorId, String foodName, String quantity, String city, String expiryTime, String status, String extraInfo) {
        this.donorId = donorId;
        this.foodName = foodName;
        this.quantity = quantity;
        this.city = city;
        this.expiryTime = expiryTime;
        this.status = status == null ? "Available" : status;
        this.extraInfo = extraInfo;
        this.createdAt = LocalDateTime.now();
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getDonorId() { return donorId; }
    public void setDonorId(Long donorId) { this.donorId = donorId; }

    public String getFoodName() { return foodName; }
    public void setFoodName(String foodName) { this.foodName = foodName; }

    public String getQuantity() { return quantity; }
    public void setQuantity(String quantity) { this.quantity = quantity; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getExpiryTime() { return expiryTime; }
    public void setExpiryTime(String expiryTime) { this.expiryTime = expiryTime; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getExtraInfo() { return extraInfo; }
    public void setExtraInfo(String extraInfo) { this.extraInfo = extraInfo; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}

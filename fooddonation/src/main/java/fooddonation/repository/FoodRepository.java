package fooddonation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import fooddonation.models.Food;
import java.util.List;

public interface FoodRepository extends JpaRepository<Food, Long> {
    List<Food> findByCityAndStatus(String city, String status);
}

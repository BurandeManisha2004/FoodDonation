package fooddonation.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import fooddonation.models.Food;
import fooddonation.service.FoodService;

@RestController
@RequestMapping("/food")
@CrossOrigin
public class FoodController {

    private final FoodService foodService;

    public FoodController(FoodService foodService) {
        this.foodService = foodService;
    }

    @PostMapping("/add")
    public Food addFood(@RequestBody Food food) {
        return foodService.addFood(food);
    }

    @GetMapping("/all")
    public List<Food> getAll() {
        return foodService.getAllFoods();
    }

    @GetMapping("/{id}")
    public Food getFood(@PathVariable Long id) {
        return foodService.getFoodById(id);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        foodService.deleteFood(id);
        return "Food deleted";
    }

    @PostMapping("/request/{foodId}/{receiverId}")
    public Food requestFood(@PathVariable Long foodId, @PathVariable Long receiverId) {
        return foodService.requestFood(foodId, receiverId);
    }

    // Receiver confirms food received
    @PostMapping("/received/{foodId}/{receiverId}")
    public Food markFoodReceived(@PathVariable Long foodId, @PathVariable Long receiverId) {
        return foodService.markFoodReceived(foodId, receiverId);
    }
}

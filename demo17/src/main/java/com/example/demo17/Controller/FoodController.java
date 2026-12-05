package com.example.demo17.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo17.Entity.FoodItem;
import com.example.demo17.Repository.FoodRepository;

@RestController
@RequestMapping("/api/food-items")
@CrossOrigin(origins = "*")
public class FoodController {

    private final FoodRepository repo;

    public FoodController(FoodRepository repo) {
        this.repo = repo;
    }

    // Add Food
    @PostMapping
    public FoodItem addFood(@RequestBody FoodItem food) {
        return repo.save(food);
    }

    // Get All Food
    @GetMapping
    public List<FoodItem> getAllFoods() {
        return repo.findAll();
    }

    // Get Food By ID
    @GetMapping("/{id}")
    public FoodItem getFoodById(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }

    // Update Food
    @PutMapping("/{id}")
    public FoodItem updateFood(@PathVariable Long id,@RequestBody FoodItem food) {

        FoodItem old = repo.findById(id).orElse(null);

        if (old == null) {
            return null;
        }

        old.setFoodName(food.getFoodName());
        old.setCategory(food.getCategory());
        old.setPrice(food.getPrice());
        old.setDescription(food.getDescription());
        old.setIsAvailable(food.getIsAvailable());

        return repo.save(old);
    }

    // Delete Food
    @DeleteMapping("/{id}")
    public String deleteFood(@PathVariable Long id) {

        FoodItem food = repo.findById(id).orElse(null);

        if (food == null) {
            return "Food not found";
        }

        repo.delete(food);

        return "Food deleted successfully";
    }
}
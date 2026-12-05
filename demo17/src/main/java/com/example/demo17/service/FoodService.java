package com.example.demo17.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo17.DAO.FoodDao;
import com.example.demo17.Entity.FoodItem;

@Service
public class FoodService {

    @Autowired
    FoodDao dao;

    public FoodItem addFood(FoodItem food) {
        return dao.save(food);
    }

    public List<FoodItem> getAllFood() {
        return dao.getAll();
    }

    public FoodItem getFoodById(Long id) {
        return dao.getById(id);
    }

    public FoodItem updateFood(Long id, FoodItem food) {
        FoodItem old = dao.getById(id);

        if (old == null) {
            return null;
        }

        old.setFoodName(food.getFoodName());
        old.setCategory(food.getCategory());
        old.setPrice(food.getPrice());
        old.setDescription(food.getDescription());
        old.setIsAvailable(food.getIsAvailable());

        return dao.save(old);
    }

    public String deleteFood(Long id) {
        FoodItem food = dao.getById(id);

        if (food == null) {
            return "Food item not found";
        }

        dao.delete(id);
        return "Food item deleted successfully";
    }
}
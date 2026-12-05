package com.example.demo17.DAO;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.example.demo17.Entity.FoodItem;
import com.example.demo17.Repository.FoodRepository;

@Repository
public class FoodDao {

    @Autowired
    FoodRepository repo;

    public FoodItem save(FoodItem food) {
        return repo.save(food);
    }

    public List<FoodItem> getAll() {
        return repo.findAll();
    }

    public FoodItem getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
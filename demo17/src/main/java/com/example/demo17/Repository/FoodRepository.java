package com.example.demo17.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo17.Entity.FoodItem;

public interface FoodRepository extends JpaRepository<FoodItem, Long> {

}
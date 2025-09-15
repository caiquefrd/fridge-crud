package dev.java5x.Fridge.service;

import dev.java5x.Fridge.model.Food;
import dev.java5x.Fridge.repository.FoodRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FoodService {

    private final FoodRepository foodRepository;

    public FoodService(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }

    //LIST
    public List<Food> getAll(){
        return foodRepository.findAll();
    }

    //CREATE
    public Food save(Food food) {
        return foodRepository.save(food);
    }

    //DELETE
    public void delete(Long id){foodRepository.deleteById(id);}
}

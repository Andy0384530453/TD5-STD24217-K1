package DishService;

import DishRepository.DishRepository;
import entity.Dish;
import entity.Ingredient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DishService {

    private final DishRepository dishRepository;

    public DishService(DishRepository dishRepository) {
        this.dishRepository = dishRepository;
    }

    public List<Dish> getAllDishes() {
        List<Dish> dishes = dishRepository.findAllDishes();
        for (Dish d : dishes) {
            d.setIngredients(dishRepository.getIngredientsByDishId(d.getId()));
        }
        return dishes;
    }

    public void updateDishIngredients(int dishId, List<Ingredient> ingredients) {
        if (!dishRepository.existsById(dishId)) {
            throw new RuntimeException("Dish.id=" + dishId + " is not found");
        }
        if (ingredients == null || ingredients.isEmpty()) {
            throw new RuntimeException("Request body is empty or invalid");
        }
        dishRepository.updateDishIngredients(dishId, ingredients);
    }
}
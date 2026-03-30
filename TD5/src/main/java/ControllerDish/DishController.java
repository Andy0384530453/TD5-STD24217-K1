package ControllerDish;

import DishService.DishService;
import IngredientService.Service;
import entity.Dish;
import entity.Ingredient;
import entity.StockMovement;
import entity.Unit;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api")
public class DishController {

    private final DishService dishService;
    private final Service ingredientService;

    public DishController(DishService dishService, Service ingredientService) {
        this.dishService = dishService;
        this.ingredientService = ingredientService;
    }


    @GetMapping("/ingredients/{id}/stock")
    public ResponseEntity<?> getIngredientStock(
            @PathVariable int id,
            @RequestParam(required = false) String at,
            @RequestParam(required = false) String unit
    ) {
        if (at == null || unit == null) {
            return ResponseEntity.status(400)
                    .body("error");
        }

        try {
            LocalDateTime date = LocalDateTime.parse(at);
            Unit unitEnum = Unit.valueOf(unit);
            double stockValue = ingredientService.getStockAt(id, date, unitEnum);
            return ResponseEntity.ok(new StockResponse(unitEnum, stockValue));
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body("Ingredient.id = " + id + " is not found");
        }
    }


    @GetMapping("/dishes")
    public ResponseEntity<List<Dish>> getAllDishes() {
        return ResponseEntity.ok(dishService.getAllDishes());
    }


    @PutMapping("/dishes/{id}/ingredients")
    public ResponseEntity<?> updateDishIngredients(
            @PathVariable int id,
            @RequestBody(required = false) List<Ingredient> ingredients
    ) {
        if (ingredients == null) {
            return ResponseEntity.status(400)
                    .body("Request body with ingredients is mandatory.");
        }

        try {
            dishService.updateDishIngredients(id, ingredients);
            return ResponseEntity.ok("Dish ingredients updated successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.status(404)
                    .body("Dish.id=" + id + " is not found");
        }
    }

    private static class StockResponse {
        public Unit unit;
        public double stock;

        public StockResponse(Unit unit, double stock) {
            this.unit = unit;
            this.stock = stock;
        }
    }
}
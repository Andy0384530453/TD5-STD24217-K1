package IngredientService;
import IngredientRepository.RepositoryIng;
import IngredientValidator.Validator;
import entity.Ingredient;
import entity.StockMovement;
import entity.StockType;
import entity.Unit;

import java.time.LocalDateTime;
import java.util.List;

@org.springframework.stereotype.Service
public class Service {

    private final RepositoryIng repo;
    private final Validator validatorIngredient;

    public Service(RepositoryIng repo, Validator validatorIngredient) {
        this.repo = repo;
        this.validatorIngredient = validatorIngredient;
    }

    public Ingredient findIngredientById(int id) {
        List<Ingredient> allIngredients = repo.findAll();


        validatorIngredient.validateIdExistence(allIngredients, id);


        Ingredient ingredient = null;
        for (Ingredient i : allIngredients) {
            if (i.getId() == id) {
                ingredient = i;
                break;
            }
        }
        return ingredient;
    }

    public List<Ingredient> getAllIngredients() {
        return repo.findAll();
    }

    public double getStockAt(int ingredientId, LocalDateTime at, Unit unit) {
        List<StockMovement> movements = repo.getStockMovementsByIngredient(ingredientId);

        if (movements.isEmpty()) throw new RuntimeException("Ingredient not found");

        double stock = 0;
        for (StockMovement sm : movements) {
            if (!sm.getCreation_datetime().isAfter(at) && sm.getUnit() == unit) {
                stock += sm.getType() == StockType.IN ? sm.getQuantity() : -sm.getQuantity();
            }
        }
        return stock;
    }
}

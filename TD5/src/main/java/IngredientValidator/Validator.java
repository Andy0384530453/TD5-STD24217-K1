package IngredientValidator;

import entity.Ingredient;

import java.util.ArrayList;
import java.util.List;

public class Validator {

    public void validateIdExistence(List<Ingredient> ingredients, int id) {
        boolean exist = false;
            for (Ingredient ing : ingredients) {
                if (ing.getId() == id) {
                    exist = true;
                    break;
                }
            }
            if (!exist) {
                throw new RuntimeException("Ingredient.id=" + id + " is not found");
            }
        }
    }


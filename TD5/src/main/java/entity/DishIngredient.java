package entity;

import jakarta.persistence.Entity;

@Entity
public class DishIngredient {
    private int id;
    private double quantity_required;
    private Unit unit;
    private Dish dish;
    private Ingredient ingredient;

    public DishIngredient(int id, double quantity_required, Unit unit, Dish dish, Ingredient ingredient) {
        this.id = id;
        this.quantity_required = quantity_required;
        this.unit = unit;
        this.dish = dish;
        this.ingredient = ingredient;
    }
    public int getId() {
        return id;
    }

    public DishIngredient setId(int id) {
        this.id = id;
        return this;
    }

    public double getQuantity_required() {
        return quantity_required;
    }

    public DishIngredient setQuantity_required(double quantity_required) {
        this.quantity_required = quantity_required;
        return this;
    }

    public Unit getUnit() {
        return unit;
    }

    public DishIngredient setUnit(Unit unit) {
        this.unit = unit;
        return this;
    }

    public Dish getDish() {
        return dish;
    }

    public DishIngredient setDish(Dish dish) {
        this.dish = dish;
        return this;
    }

    public Ingredient getIngredient() {
        return ingredient;
    }

    public DishIngredient setIngredient(Ingredient ingredient) {
        this.ingredient = ingredient;
        return this;
    }

    @Override
    public String toString() {
        return "DishIngredient{" +
                "id=" + id +
                ", quantity_required=" + quantity_required +
                ", unit=" + unit +
                ", dish=" + dish +
                ", ingredient=" + ingredient +
                '}';
    }



}

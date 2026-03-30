package entity;

import jakarta.persistence.Entity;

import java.time.LocalDateTime;

@Entity
public class StockMovement {



    private int id;
    private double quantity;
    private StockType type;
    private Unit unit;
    private Ingredient ingredient;
    LocalDateTime creation_datetime;


    public StockMovement(int id, double quantity, StockType type, Unit unit, Ingredient ingredient, LocalDateTime creation_datetime) {
        this.id = id;
        this.quantity = quantity;
        this.type = type;
        this.unit = unit;
        this.ingredient = ingredient;
        this.creation_datetime = creation_datetime;
    }
    public int getId() {
        return id;
    }

    public StockMovement setId(int id) {
        this.id = id;
        return this;
    }

    public double getQuantity() {
        return quantity;
    }

    public StockMovement setQuantity(double quantity) {
        this.quantity = quantity;
        return this;
    }

    public StockType getType() {
        return type;
    }

    public StockMovement setType(StockType type) {
        this.type = type;
        return this;
    }

    public Unit getUnit() {
        return unit;
    }

    public StockMovement setUnit(Unit unit) {
        this.unit = unit;
        return this;
    }

    public Ingredient getIngredient() {
        return ingredient;
    }

    public StockMovement setIngredient(Ingredient ingredient) {
        this.ingredient = ingredient;
        return this;
    }

    public LocalDateTime getCreation_datetime() {
        return creation_datetime;
    }

    public StockMovement setCreation_datetime(LocalDateTime creation_datetime) {
        this.creation_datetime = creation_datetime;
        return this;
    }


    @Override
    public String toString() {
        return "StockMovement{" +
                "id=" + id +
                ", quantity=" + quantity +
                ", type=" + type +
                ", unit=" + unit +
                ", ingredient=" + ingredient +
                ", creation_datetime=" + creation_datetime +
                '}';
    }

}

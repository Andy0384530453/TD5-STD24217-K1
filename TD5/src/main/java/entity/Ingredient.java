package entity;

import jakarta.persistence.Entity;

@Entity
public class Ingredient {
    private int  id;
    private String name;
    private double price;
    private IngredientEnum category;

    public Ingredient(int id, String name, double price, IngredientEnum category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public int getId() {
        return id;
    }

    public Ingredient setId(int id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public Ingredient setName(String name) {
        this.name = name;
        return this;
    }

    public double getPrice() {
        return price;
    }

    public Ingredient setPrice(int price) {
        this.price = price;
        return this;
    }

    public IngredientEnum getCategory() {
        return category;
    }

    public Ingredient setCategory(IngredientEnum category) {
        this.category = category;
        return this;
    }

    @Override
    public String toString() {
        return "Ingredient{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", category=" + category +
                '}';
    }


}

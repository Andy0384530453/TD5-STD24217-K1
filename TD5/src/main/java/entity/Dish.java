package entity;

import jakarta.persistence.Entity;
import java.util.List;

@Entity
public class Dish {

    private int id;
    private String name;
    private DishEnum dish_type;
    private double selling_price;
    private List<Ingredient> ingredients;

    public Dish(int id, String name, DishEnum dish_type, double selling_price) {
        this.id = id;
        this.name = name;
        this.dish_type = dish_type;
        this.selling_price = selling_price;
    }

    public int getId() { return id; }
    public Dish setId(int id) {

        this.id = id; return this; }

    public String getName() { return name; }
    public Dish setName(String name) { this.name = name; return this; }

    public DishEnum getDish_type() { return dish_type; }
    public Dish setDish_type(DishEnum dish_type) { this.dish_type = dish_type; return this; }

    public double getSelling_price() { return selling_price; }
    public Dish setSelling_price(double selling_price) { this.selling_price = selling_price; return this; }

    public List<Ingredient> getIngredients() { return ingredients; }
    public Dish setIngredients(List<Ingredient> ingredients) { this.ingredients = ingredients; return this; }

    @Override
    public String toString() {
        return "Dish{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", dish_type=" + dish_type +
                ", selling_price=" + selling_price +
                ", ingredients=" + ingredients +
                '}';
    }
}
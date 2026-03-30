package DishRepository;

import entity.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DishRepository {

    private final JdbcTemplate jdbcTemplate;

    public DishRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    public List<Dish> findAllDishes() {
        String sql = "SELECT id_dish, name, dish_type, selling_price FROM Dish";

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new Dish(
                        rs.getInt("id_dish"),
                        rs.getString("name"),
                        DishEnum.valueOf(rs.getString("dish_type")),
                        rs.getDouble("selling_price")
                )
        );
    }

    public List<Ingredient> getIngredientsByDishId(int dishId) {
        String sql = "SELECT i.id_ingredient, i.name, i.price, i.category " +
                "FROM DishIngredient di " +
                "JOIN Ingredient i ON di.id_ingredient = i.id_ingredient " +
                "WHERE di.id_dish = ?";

        return jdbcTemplate.query(sql, new Object[]{dishId}, (rs, rowNum) ->
                new Ingredient(
                        rs.getInt("id_ingredient"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        IngredientEnum.valueOf(rs.getString("category"))
                )
        );
    }


    public boolean existsById(int dishId) {
        String sql = "SELECT COUNT(*) FROM Dish WHERE id_dish = ?";
        Integer count = jdbcTemplate.queryForObject(sql, new Object[]{dishId}, Integer.class);
        return count != null && count > 0;
    }

    public void updateDishIngredients(int dishId, List<Ingredient> ingredients) {

        String deleteSql = "DELETE FROM DishIngredient WHERE id_dish = ?";
        jdbcTemplate.update(deleteSql, dishId);


        String insertSql = "INSERT INTO DishIngredient (id_dish, id_ingredient, quantity_required, unit) VALUES (?, ?, ?, ?)";
        for (Ingredient i : ingredients) {

            String checkSql = "SELECT COUNT(*) FROM Ingredient WHERE id_ingredient = ?";
            Integer count = jdbcTemplate.queryForObject(checkSql, new Object[]{i.getId()}, Integer.class);
            if (count != null && count > 0) {

                jdbcTemplate.update(insertSql, dishId, i.getId(), 1.0, "PCS");
            }
        }
    }
}
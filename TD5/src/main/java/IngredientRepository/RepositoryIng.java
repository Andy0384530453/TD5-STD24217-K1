package IngredientRepository;


import entity.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;



@Repository

public class RepositoryIng {

    private JdbcTemplate jdbcTemplate;

    public RepositoryIng (JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Ingredient> findAll() {
        String sql = "SELECT id_ingredient, name, price, category FROM Ingredient";

        return jdbcTemplate.query(sql, (rs, rowNum) -> new Ingredient(
                rs.getInt("id_ingredient"),
                rs.getString("name"),
                rs.getDouble("price"),
                IngredientEnum.valueOf(rs.getString("category"))
        ));
    }
    public List<StockMovement> getStockMovementsByIngredient(int ingredientId) {
        String sql = "SELECT id_stockmovement, id_ingredient, quantity, type, unit, creation_datetime " +
                "FROM StockMovement " +
                "WHERE id_ingredient = ?";

        List<StockMovement> movements = jdbcTemplate.query(sql, new Object[]{ingredientId}, (rs, rowNum) -> {
            StockType type = StockType.valueOf(rs.getString("type"));
            Unit unit = Unit.valueOf(rs.getString("unit"));
            LocalDateTime datetime = rs.getTimestamp("creation_datetime").toLocalDateTime();


            List<Ingredient> allIngredients = findAll();
            Ingredient ingredient = null;
            for (Ingredient i : allIngredients) {
                if (i.getId() == ingredientId) {
                    ingredient = i;
                    break;
                }
            }
            if (ingredient == null) {
                throw new RuntimeException("Ingredient not found");
            }

            return new StockMovement(
                    rs.getInt("id_stockmovement"),
                    rs.getDouble("quantity"),
                    type,
                    unit,
                    ingredient,
                    datetime
            );
        });

        return movements;
    }
}


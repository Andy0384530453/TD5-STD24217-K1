package IngredientController;

import IngredientRepository.RepositoryIng;
import IngredientService.Service;
import entity.Ingredient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class IngredientController {
    private final RepositoryIng ingRepo;
    private final Service serviceIngredient;

    public IngredientController(RepositoryIng ingRepo, Service serviceIngredient) {
        this.ingRepo = ingRepo;
        this.serviceIngredient = serviceIngredient;
    }

    @GetMapping("/ingredients")
    public ResponseEntity<List<Ingredient>> getIngredient() {
        try {
            return ResponseEntity.ok(ingRepo.findAll());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
    @GetMapping("/ingredient/{id}")
    public ResponseEntity<?> findIngredientGroupById(@PathVariable int id){
        try{
            return ResponseEntity.ok()
                    .body(serviceIngredient.findIngredientById(id));
        }catch (Exception e){
            String message = "ingredient.id " + id  + "is not found";
            return ResponseEntity.status(404)
                    .body(message);

        }


    }

}

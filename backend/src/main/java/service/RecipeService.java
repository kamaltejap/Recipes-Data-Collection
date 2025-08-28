package service;
import model.Recipe;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface RecipeService {
    Page<Recipe> getAllRecipes(Pageable pageable);
    Page<Recipe> searchRecipes(Double minRating, Integer maxCalories, String title, Pageable pageable);
}

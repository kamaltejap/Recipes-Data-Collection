package controller;
import model.Recipe;
import service.RecipeService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/recipes")
public class RecipeController {

    private final RecipeService recipeService;

    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    // ✅ GET /api/recipes?page=1&limit=10
    @GetMapping
    public Page<Recipe> getAllRecipes(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int limit) {
        Pageable pageable = PageRequest.of(page, limit);
        return recipeService.getAllRecipes(pageable);
    }

    // ✅ GET /api/recipes/search?calories=400&title=pie&rating=4.5
    @GetMapping("/search")
    public Page<Recipe> searchRecipes(
            @RequestParam(required = false) Double rating,
            @RequestParam(required = false) Integer calories,
            @RequestParam(required = false) String title,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int limit) {
        Pageable pageable = PageRequest.of(page, limit);
        return recipeService.searchRecipes(rating, calories, title, pageable);
    }
}

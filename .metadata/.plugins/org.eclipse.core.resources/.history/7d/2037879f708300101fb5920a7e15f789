package controller;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import model.Recipe;
import service.RecipeService;

@RestController
@RequestMapping("/api/recipes")
public class RecipeController {

    @Autowired
    private RecipeService recipeService;

    // 🔹 API 1: Get all recipes (Paginated & Sorted)
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllRecipes(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit) {

        Page<Recipe> recipePage = recipeService.getAllRecipes(page, limit);

        Map<String, Object> response = new HashMap<>();
        response.put("page", page);
        response.put("limit", limit);
        response.put("total", recipePage.getTotalElements());
        response.put("data", recipePage.getContent());

        return ResponseEntity.ok(response);
    }

    // 🔹 API 2: Search recipes
    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> searchRecipes(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String cuisine,
            @RequestParam(required = false) String calories,
            @RequestParam(required = false, name="total_time") String totalTime,
            @RequestParam(required = false) String rating) {

        List<Recipe> results = recipeService.searchRecipes(title, cuisine, calories, totalTime, rating);

        Map<String, Object> response = new HashMap<>();
        response.put("data", results);

        return ResponseEntity.ok(response);
    }
}


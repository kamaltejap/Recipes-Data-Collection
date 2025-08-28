package service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import jakarta.persistence.criteria.Predicate;
import model.Recipe;
import repository.RecipeRepository;

@Service
public class RecipeService {

    @Autowired
    private RecipeRepository recipeRepository;

    // 🔹 API 1: Get all recipes (paginated & sorted by rating desc)
    public Page<Recipe> getAllRecipes(int page, int limit) {
        Pageable pageable = PageRequest.of(page - 1, limit, Sort.by("rating").descending());
        return recipeRepository.findAll(pageable);
    }

    // 🔹 API 2: Search recipes
    public List<Recipe> searchRecipes(String title, String cuisine, String calories,
                                      String totalTime, String rating) {

        Specification<Recipe> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (title != null && !title.isEmpty()) {
                predicates.add(cb.like(cb.lower(root.get("title")), "%" + title.toLowerCase() + "%"));
            }

            if (cuisine != null && !cuisine.isEmpty()) {
                predicates.add(cb.equal(root.get("cuisine"), cuisine));
            }

            if (rating != null && !rating.isEmpty()) {
                if (rating.startsWith(">=")) {
                    predicates.add(cb.greaterThanOrEqualTo(root.get("rating"),
                            Float.valueOf(rating.substring(2))));
                } else if (rating.startsWith("<=")) {
                    predicates.add(cb.lessThanOrEqualTo(root.get("rating"),
                            Float.valueOf(rating.substring(2))));
                } else if (rating.startsWith("=")) {
                    predicates.add(cb.equal(root.get("rating"),
                            Float.valueOf(rating.substring(1))));
                }
            }

            if (totalTime != null && !totalTime.isEmpty()) {
                if (totalTime.startsWith(">=")) {
                    predicates.add(cb.greaterThanOrEqualTo(root.get("totalTime"),
                            Integer.valueOf(totalTime.substring(2))));
                } else if (totalTime.startsWith("<=")) {
                    predicates.add(cb.lessThanOrEqualTo(root.get("totalTime"),
                            Integer.valueOf(totalTime.substring(2))));
                } else if (totalTime.startsWith("=")) {
                    predicates.add(cb.equal(root.get("totalTime"),
                            Integer.valueOf(totalTime.substring(1))));
                }
            }

            if (calories != null && !calories.isEmpty()) {
                if (calories.startsWith(">=")) {
                    predicates.add(cb.greaterThanOrEqualTo(root.get("calories"),
                            Integer.valueOf(calories.substring(2))));
                } else if (calories.startsWith("<=")) {
                    predicates.add(cb.lessThanOrEqualTo(root.get("calories"),
                            Integer.valueOf(calories.substring(2))));
                } else if (calories.startsWith("=")) {
                    predicates.add(cb.equal(root.get("calories"),
                            Integer.valueOf(calories.substring(1))));
                }
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        return recipeRepository.findAll(spec, Sort.by("rating").descending());
    }
}

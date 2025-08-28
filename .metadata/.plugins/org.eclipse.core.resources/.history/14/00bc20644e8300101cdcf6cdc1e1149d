package util;
import java.io.File;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import model.Recipe;
import repository.RecipeRepository;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private RecipeRepository recipeRepository;

    @Override
    public void run(String... args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();

        // 🔹 Read JSON file into List<Recipe>
        List<Recipe> recipes = mapper.readValue(
                new File("C:\\Users\\VISHWATEJA PASHAM\\Downloads\\US_recipes.json"),
                new TypeReference<List<Recipe>>() {}
        );

        // 🔹 Save to DB
        recipeRepository.saveAll(recipes);

        System.out.println("✅ JSON data inserted into database!");
    }
}

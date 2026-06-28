package com.example.demo;

import com.example.demo.model.Recipe;
import com.example.demo.repoistory.RecipeRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.DeserializationFeature;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.io.InputStream;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final RecipeRepository recipeRepository;

    public DataLoader(RecipeRepository recipeRepository) {
        this.recipeRepository = recipeRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        // read JSON from resources folder
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream("recipes.json");
        if (inputStream == null) {
            System.out.println("recipes.json not found!");
            return;
        }

        TypeReference<List<Recipe>> typeRef = new TypeReference<>() {};
        List<Recipe> recipes = mapper.readValue(inputStream, typeRef);

        recipeRepository.saveAll(recipes);
        System.out.println("Recipes loaded: " + recipes.size());
    }
}
package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.repoistory.RecipeRepository;
import com.example.demo.model.Recipe;

import java.util.List;

@Service
public class RecipeService {

    @Autowired
    private RecipeRepository repository;

    public Recipe addRecipe(Recipe recipe) {
        return repository.save(recipe);
    }
    public List<Recipe> getByCuisine(String cuisine) {
        return repository.findByCuisineContainingIgnoreCase(cuisine);
    }

    public List<Recipe> getAllRecipes() {
        return repository.findAll();
    }

    public Recipe getRecipeById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteRecipe(Long id) {
        repository.deleteById(id);
    }
}
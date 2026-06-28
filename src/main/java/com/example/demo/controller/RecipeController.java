package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demo.service.RecipeService;
import com.example.demo.model.Recipe;

import java.util.List;

@RestController
@RequestMapping("/recipes")
public class RecipeController {

    @Autowired
    private RecipeService service;

    @PostMapping
    public Recipe create(@RequestBody Recipe recipe) {
        return service.addRecipe(recipe);
    }

    @GetMapping
    public List<Recipe> getAll() {
        return service.getAllRecipes();
    }
    @GetMapping("/search/cuisine")
    public List<Recipe> getByCuisine(@RequestParam String cuisine) {
        return service.getByCuisine(cuisine);
    }

    @GetMapping("/{id}")
    public Recipe getById(@PathVariable Long id) {
        return service.getRecipeById(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteRecipe(id);
        return "Deleted Successfully";
    }
}
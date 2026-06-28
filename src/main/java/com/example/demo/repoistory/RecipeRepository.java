package com.example.demo.repoistory;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.model.Recipe;

import java.util.List;

public interface RecipeRepository extends JpaRepository<Recipe, Long> {
    List<Recipe> findByCuisineContainingIgnoreCase(String cuisine);
}

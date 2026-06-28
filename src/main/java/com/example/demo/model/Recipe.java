package com.example.demo.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Recipe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String continent;
    private String countryState;
    private String cuisine;
    private String title;
    private double rating;
    private int totalTime;
    private int prepTime;
    private int cookTime;
    private String description;
    private String serves;

    @ElementCollection
    private List<String> ingredients;

    @ElementCollection
    private List<String> instructions;

    public Recipe() {} // MUST have this

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getContinent() { return continent; }
    public void setContinent(String continent) { this.continent = continent; }
    public String getCountryState() { return countryState; }
    public void setCountryState(String countryState) { this.countryState = countryState; }
    public String getCuisine() { return cuisine; }
    public void setCuisine(String cuisine) { this.cuisine = cuisine; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }
    public int getTotalTime() { return totalTime; }
    public void setTotalTime(int totalTime) { this.totalTime = totalTime; }
    public int getPrepTime() { return prepTime; }
    public void setPrepTime(int prepTime) { this.prepTime = prepTime; }
    public int getCookTime() { return cookTime; }
    public void setCookTime(int cookTime) { this.cookTime = cookTime; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getServes() { return serves; }
    public void setServes(String serves) { this.serves = serves; }
    public List<String> getIngredients() { return ingredients; }
    public void setIngredients(List<String> ingredients) { this.ingredients = ingredients; }
    public List<String> getInstructions() { return instructions; }
    public void setInstructions(List<String> instructions) { this.instructions = instructions; }
}
package model;

import exception.VegetableException;

/**
 * Abstract class representing the basic characteristics of a vegetable.
 * This serves as the root of the vegetable hierarchy.
 */
public abstract class Vegetable {
    private String name;
    private double weightInGrams; 
    private double caloriesPer100g;

    /**
     * Constructor for the Vegetable class.
     *
     * @param name            The name of the vegetable.
     * @param weightInGrams   The weight of the vegetable in grams.
     * @param caloriesPer100g The caloric value per 100 grams.
     * @throws VegetableException If weight is <= 0 or calories are < 0.
     */
    public Vegetable(String name, double weightInGrams, double caloriesPer100g) throws VegetableException {
        if (weightInGrams <= 0) {
            throw new VegetableException("Error: Vegetable weight '" + name + "' cannot be " + weightInGrams);
        }
        if (caloriesPer100g < 0) {
            throw new VegetableException("Error: Calories for '" + name + "' cannot be negative.");
        }
        
        this.name = name;
        this.weightInGrams = weightInGrams;
        this.caloriesPer100g = caloriesPer100g;
    }
    /**
    * Calculates the total calories for this specific instance based on its weight.
     *
     * @return The total calories.
     */
    public double calculateTotalCalories() {
        return (weightInGrams / 100.0) * caloriesPer100g;
    }

    public String getName() { 
        return name; 
    }

    public double getWeightInGrams() { 
        return weightInGrams; 
    }
    
    public double getCaloriesPer100g() {
         return caloriesPer100g; 
    }

    @Override
    public String toString() {
        return String.format("%-15s | Weight: %3.0f g | Cal/100g: %4.1f | Total: %5.1f kcal", 
                name, weightInGrams, caloriesPer100g, calculateTotalCalories());
    }
}

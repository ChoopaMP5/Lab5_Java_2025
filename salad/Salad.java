package salad;

import model.Vegetable;
import exception.VegetableException;
import exception.InvalidCalorieRangeException;
import exception.VegetableNotFoundException;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Container class representing a Salad.
 * Manages a collection of vegetables and provides methods for
 * calculation, sorting, and searching.
 */
public class Salad {
    private List<Vegetable> ingredients;

    /**
     * Default constructor initializing an empty salad.
     */
    public Salad() {
        this.ingredients = new ArrayList<>();
    }

    /**
     * Adds a vegetable ingredient to the salad.
     *
     * @param vegetable The vegetable object to add.
     * @throws VegetableException If the vegetable is null.
     */
    public void addIngredient(Vegetable vegetable) throws VegetableException {
        if (vegetable == null) {
        throw new VegetableException("Cannot add a null vegetable to the salad");
    }
    ingredients.add(vegetable);
    }

    /**
     * Calculates the total calorie count of the entire salad.
     *
     * @return The sum of total calories of all ingredients.
     */
    public double calculateTotalCalories() {
        double total = 0;
        for (Vegetable v : ingredients) {
            total += v.calculateTotalCalories();
        }
        return total;
    }

    /**
     * Sorts the ingredients in the list by weight (ascending).
     */
    public void sortIngredientsByWeight() {
        ingredients.sort(Comparator.comparingDouble(Vegetable::getWeightInGrams));
    }

    /**
     * Finds vegetables in the salad that fall within a specific total calorie range.
     *
     * @param min The minimum calorie threshold.
     * @param max The maximum calorie threshold.
     * @return A list of vegetables matching the criteria.
     */
    public List<Vegetable> findVegetablesByCaloriesRange(double min, double max) 
            throws InvalidCalorieRangeException, VegetableNotFoundException {

        if (min < 0 || max < 0) {
            throw new InvalidCalorieRangeException("Calorie range cannot be negative.");
        }
        if (min > max) {
            throw new InvalidCalorieRangeException("Minimum calories (" + min + ") cannot be greater than maximum (" + max + ").");
        }

        List<Vegetable> result = new ArrayList<>();
        for (Vegetable v : ingredients) {
            double cal = v.calculateTotalCalories();
            if (cal >= min && cal <= max) {
                result.add(v);
            }
        }

        if (result.isEmpty()) {
            throw new VegetableNotFoundException("No vegetables found with calories between " + min + " and " + max + ".");
        }

        return result;
    }

    

    /**
     * Prints the list of ingredients to the console.
     */
    public void printIngredients() {
        if (ingredients.isEmpty()) {
            System.out.println("The salad is empty");
        } else {
            ingredients.forEach(System.out::println);
        }
    }
}

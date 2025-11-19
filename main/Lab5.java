package main;

import exception.InvalidCalorieRangeException;
import exception.VegetableException;
import exception.VegetableNotFoundException;
import salad.Salad;
import model.Carrot;
import model.Cucumber;
import model.Tomato;
import model.Vegetable;

import java.util.List;

/**
 * Main class to demonstrate the Vegetable Hierarchy application.
 */
public class Lab5 {
    public static void main(String[] args) {
        Salad salad = new Salad();

        try {
            Vegetable t1 = new Tomato("Cherry", 150, 18);
            Vegetable c1 = new Cucumber(200, 15);
            Vegetable car1 = new Carrot(100, 41);

            salad.addIngredient(t1);
            salad.addIngredient(c1);
            salad.addIngredient(car1);

            //EXCEPTION HANDLING
            System.out.println("\nAttempting to add a vegetable with invalid weight:");
            Vegetable badTomato = new Tomato("Bad", -50, 18); 
            salad.addIngredient(badTomato);

        } catch (VegetableException e) {
            // Handling the expected custom exception
            System.err.println("!!! WARNING: " + e.getMessage());
        } catch (Exception e) {
            // Handling any other unexpected errors
            System.err.println("Critical Error: " + e.getMessage());
        }

        System.out.println("\nSalad Composition");
        salad.printIngredients();

        System.out.println("\nTotal Salad Calories: " + salad.calculateTotalCalories() + " kcal");

        System.out.println("\nSorting by Weight");
        salad.sortIngredientsByWeight();
        salad.printIngredients();

        try {
            double minCalories = 30;
            double maxCalories = 41;

            System.out.println("\nVegetables with calories between " + minCalories + " and " + maxCalories + " kcal in salad");
            List<Vegetable> found = salad.findVegetablesByCaloriesRange(minCalories, maxCalories);
            found.forEach(System.out::println);
            
        } catch (InvalidCalorieRangeException e) {
            // Handles cases where min > max or negative values
            System.err.println("Range Error: " + e.getMessage());
        } catch (VegetableNotFoundException e) {
            // Handles cases where search yielded no results
            System.err.println("Search Result: " + e.getMessage());
        } catch (Exception e) {
            // Safety net for other errors
            System.err.println("Error during search: " + e.getMessage());
        }
    }
}

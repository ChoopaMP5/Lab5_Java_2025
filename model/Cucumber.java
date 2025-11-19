package model;

import exception.VegetableException;

/**
 * Represents a Cucumber vegetable.
 */
public class Cucumber extends Vegetable {
    
    /**
     * Constructor for Cucumber.
     *
     * @param weight The weight in grams.
     * @param cal    The calories per 100g.
     * @throws VegetableException If validation fails.
     */
    public Cucumber(double weight, double cal) throws VegetableException {
        super("Cucumber", weight, cal);
    }
}

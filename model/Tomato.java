package model;

import exception.VegetableException;

public class Tomato extends Vegetable {
    
    /**
     * Constructor for Tomato.
     *
     * @param variety The variety of the tomato (e.g., Cherry).
     * @param weight  The weight in grams.
     * @param cal     The calories per 100g.
     * @throws VegetableException If validation fails.
     */
    public Tomato(String variety, double weight, double cal) throws VegetableException {
        super("Tomato (" + variety + ")", weight, cal);
    }
}

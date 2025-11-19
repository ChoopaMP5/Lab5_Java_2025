package model;

import exception.VegetableException;

public class Carrot extends Vegetable {
    
    /**
     * Constructor for Carrot.
     *
     * @param weight The weight in grams.
     * @param cal    The calories per 100g.
     * @throws VegetableException If validation fails.
     */
    public Carrot(double weight, double cal) throws VegetableException {
        super("Carrot", weight, cal);
    }
}

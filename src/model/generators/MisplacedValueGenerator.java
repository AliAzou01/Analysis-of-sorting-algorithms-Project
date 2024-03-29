package model.generators;

import java.util.Random;

/**
 * Générateur de tableau avec une valeur mal placée.
 */
public class MisplacedValueGenerator extends Generator implements ArrayGenerator {

    public MisplacedValueGenerator(int size) {
        super(size);
    }

    /**
     * Génère un tableau avec une valeur mal placée.
     * 
     * @return Le tableau généré avec une valeur mal placée.
     */
    @Override
    public int[] generate() {
        tab = new int[size];
        Random rand = new Random();
        
        int idx = rand.nextInt(size);
        for (int i = 0; i < tab.length; i++) {
            tab[i] = i;
        }
        tab[idx] = rand.nextInt(size) + size;
        return tab;
    }

    public double getDisorderPercentage(){
        return 0;
    }

}

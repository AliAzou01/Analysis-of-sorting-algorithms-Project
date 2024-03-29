package model.generators;

/**
 * Générateur de tableau avec des valeurs répétées de manière cyclique.
 */
public class RepeatedGenerator extends Generator implements ArrayGenerator {

    public RepeatedGenerator(int size) {
        super(size);
    }

    /**
     * Génère un tableau avec des valeurs répétées de manière cyclique.
     * Les valeurs sont répétées à partir de 0 jusqu'à 4 inclusivement.
     * 
     * @return Le tableau avec des valeurs répétées.
     */
    @Override
    public int[] generate() {
        tab = new int[size];
        for (int i = 0; i < size; i++) {
            tab[i] = i % 5; // 5 fixed values repeated
        }
        return tab;
    }

    public double getDisorderPercentage(){
        return 0;
    }

}

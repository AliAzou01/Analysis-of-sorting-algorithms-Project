package model.generators;

/**
 * Implémente un générateur de tableau avec des valeurs disposées dans l'ordre
 * inverse.
 */
public class ReversedGenerator extends Generator implements ArrayGenerator {

    public ReversedGenerator(int size) {
        super(size);
    }

    /**
     * Génère un tableau avec des valeurs disposées dans l'ordre inverse.
     * Les valeurs sont attribuées de manière décroissante, commençant par la valeur
     * la plus grande jusqu'à 1.
     * 
     * @return Le tableau avec des valeurs disposées dans l'ordre inverse.
     */
    @Override
    public int[] generate() {
        tab = new int[size];
        for (int i = 0; i < size; i++) {
            tab[i] = size - i;
        }
        return tab;
    }

    public double getDisorderPercentage(){
        return 0;
    }

}

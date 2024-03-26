package model.generators;

import java.util.Random;

/**
 * Générateur de tableau avec un pourcentage de désordre
 * spécifié.
 */
public class RandomGenerator extends Generator implements ArrayGenerator {
    private double disorderPercentage, realPercentage;
    private int nb_differences;

    public RandomGenerator(int size, double disorderPercentage) {
        super(size);
         if (size <= 0) {
            throw new IllegalArgumentException("La taille doit être supérieure à zéro.");
        }
        
        if (disorderPercentage < 0 || disorderPercentage > 100) {
            throw new IllegalArgumentException("Le pourcentage de désordre doit être compris entre 0 et 100.");
        }
        this.disorderPercentage = disorderPercentage;
        this.realPercentage = 0;
        this.nb_differences = 0;
        tab = new int[size];
        for (int i = 0; i < size; i++) {
            tab[i] = i;
        }
    }

    /**
     * Génère un tableau avec un pourcentage de désordre spécifié.
     * 
     * @return Le tableau généré.
     */
    @Override
    public int[] generate() {
        return this.swap_random();
    }

    /**
     * Effectue des permutations aléatoires dans le tableau pour introduire du
     * désordre.
     * Le nombre de permutations est ajusté jusqu'à ce que le pourcentage de
     * désordre souhaité soit atteint.
     * 
     * @return Le tableau avec le désordre introduit.
     */
    private int[] swap_random() {

        int res[] = new int[size];
        // faire une copie du tableau trié (on utilise tab pour le calcul du desordre
        // par la suite)
        for (int i = 0; i < size; i++) {
            res[i] = tab[i];
        }

        int idx1, idx2, progress = 0;
        int nb_swaps = (int) ((disorderPercentage * size) / (100 * 2));// nombre minimum de permutation a effectuer
        Random rand = new Random();
        // tant qu'on a pas atteint le pourcentage de desordre souhaité
        while (!isAcceptablePercentage()) {

            do {
                idx1 = rand.nextInt(this.size);
                idx2 = rand.nextInt(this.size);
            } while (idx1 == idx2 || (res[idx1] == idx2 || res[idx2] == idx1));// choisir deux indices distinct et faire
                                                                               // en sorte que la permutation n'emmene
                                                                               // pas vers la position initial

            int tmp = res[idx1];
            res[idx1] = res[idx2];
            res[idx2] = tmp;

            progress++;
            // apres avoir fini le nb min de permutation on effectue un calcul de
            // pourcentage reel pour voir combien de permutation reste pour atteindre le
            // pourcentage souhaité(pour ne pas effectuer "calculateRealPercentage(res);"
            // plusieurs fois inutilement)
            if (progress == (nb_swaps - nb_differences / 2)) {
                calculateRealPercentage(res);
                progress = 0;// pour faire uniquement les permutations restantes
            }

        }

        return res;
    }

    /**
     * Vérifie si le pourcentage de désordre est acceptable.
     * Le pourcentage est considéré comme acceptable s'il est suffisamment proche de
     * la valeur spécifiée.
     * 
     * @return true si le pourcentage de désordre est acceptable, sinon false.
     */
    public boolean isAcceptablePercentage() {
        if (size < 20) {
            if (this.realPercentage <= disorderPercentage + 20 && this.realPercentage >= disorderPercentage - 20) {
                return true;// vrai pour une valeur suffisamment proche du pourcentage demandé
            }
        }
        if (this.realPercentage <= disorderPercentage + 3 && this.realPercentage >= disorderPercentage - 3) {
            return true;// vrai pour une valeur suffisamment proche du pourcentage demandé
        }

        return false;
    }

    /**
     * Calcule le pourcentage de désordre réel entre le tableau généré et le tableau
     * initial.
     * 
     * @param disorderedTable Le tableau avec le désordre introduit.
     */
    public void calculateRealPercentage(int[] disorderedTable) {
        realPercentage = 0;
        nb_differences = 0;
        for (int i = 0; i < disorderedTable.length; i++) {
            if (disorderedTable[i] != tab[i]) {
                nb_differences++;
            } // nb de differences entre le tableau généré (disorderedTable) et le tableau
              // initial (tab)
        }

        realPercentage = (nb_differences * 100) / (double) tab.length;// calcul du pourcentage reel

    }

    public double getDisorderPercentage() {
        return disorderPercentage;
    }

    public void setDisorderPercentage(double disorderPercentage) {
        this.disorderPercentage = disorderPercentage;
    }

    public double getRealPercentage() {
        return realPercentage;
    }

    public void setRealPercentage(double realPercentage) {
        this.realPercentage = realPercentage;
    }

    public int getNb_differences() {
        return nb_differences;
    }

    public void setNb_differences(int nb_differences) {
        this.nb_differences = nb_differences;
    }

}

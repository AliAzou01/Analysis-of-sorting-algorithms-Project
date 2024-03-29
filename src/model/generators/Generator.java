package model.generators;

/**
 * Classe abstraite définissant un générateur de tableaux.
 */
public abstract class Generator {
    protected int[] tab;
    protected int size;

    /**
     * Initialise un générateur avec la taille spécifiée.
     * 
     * @param size La taille du tableau à générer.
     */
    public Generator(int size) {
        this.size = size;

    }

    /**
     * Renvoie le tableau généré.
     * 
     * @return Le tableau généré.
     */
    public int[] getTab() {
        return this.tab;
    }

    /**
     * Méthode abstraite pour générer un tableau.
     * 
     * @return Le tableau généré.
     */
    public abstract int[] generate();

    /**
     * Méthode qui retourne le pocentage désordre du tableau.
     * 
     * @return porcentage du tableau
     */
    public abstract double getDisorderPercentage();

}

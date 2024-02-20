package model.generators;

/**
 * L'interface ArrayGenerator définit une méthode pour générer un tableau d'entiers.
 */
public interface ArrayGenerator {
    /**
     * Génère un tableau d'entiers selon une certaine logique spécifique implémentée par les classes concrètes.
     *
     * @return Le tableau d'entiers généré.
     */
    int[] generate();
}
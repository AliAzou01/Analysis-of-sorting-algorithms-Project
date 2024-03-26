package view;

import model.algorithms.*;
import javax.swing.*;

/**
 * Cette classe SwingWorker exécute un algorithme de tri en arrière-plan.
 * Elle permet d'exécuter des algorithmes de tri de manière asynchrone afin de ne pas bloquer l'interface utilisateur.
 */
public class AlgorithmWorker extends SwingWorker<Void, Void> {
    private Algorithm algorithm;
    private int[] tab;

    /**
     * Constructeur de la classe AlgorithmWorker.
     * 
     * @param algorithm L'algorithme de tri à exécuter.
     * @param tab Le tableau à trier.
     */
    public AlgorithmWorker(Algorithm algorithm, int[] tab) {
        this.algorithm = algorithm;
        this.tab = tab;
    }

    /**
     * Méthode principale exécutant le tri en arrière-plan.
     * 
     * @throws Exception Si une exception se produit pendant l'exécution du tri.
     */
    @Override
    protected Void doInBackground() throws Exception {
        algorithm.sort(tab);
        return null;
    }
}
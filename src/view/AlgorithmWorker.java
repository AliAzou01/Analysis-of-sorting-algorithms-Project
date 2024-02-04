package view;

import model.Algorithms.*;
import javax.swing.*;

public class AlgorithmWorker extends SwingWorker<Void, Void> {
    private Algorithm algorithm;
    private int[] tab;

    public AlgorithmWorker(Algorithm algorithm, int[] tab) {
        this.algorithm = algorithm;
        this.tab = tab;
    }

    @Override
    protected Void doInBackground() throws Exception {
        algorithm.sort(tab);
        System.out.println("c'est fini");
        return null;
    }
}


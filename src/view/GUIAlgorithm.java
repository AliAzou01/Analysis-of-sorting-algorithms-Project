package view;

import javax.swing.*;

import model.algorithms.Algorithm;
import model.generators.*;
import utils.EcouteurModele;

import java.awt.*;
import java.awt.event.*;

/**
 * Cette classe représente l'interface graphique pour visualiser l'exécution
 * d'un algorithme de tri.
 * Elle permet à l'utilisateur de choisir un algorithme, de spécifier les
 * détails de la génération du tableau à trier,
 * et d'afficher les étapes de tri ainsi que les statistiques d'exécution.
 */
public class GUIAlgorithm extends JFrame implements ActionListener, EcouteurModele {
    private BarChart algorithmPanel;
    private JPanel bottomPanel, detailPanel;
    private JButton restart, start;
    private JLabel nbComparisonLabel, execTimeLabel;
    private int nbComparison;
    private double execTime;
    private String genType;
    private Algorithm algorithm;
    private int[] tab;

    /**
     * Constructeur de la classe GUIAlgorithm.
     * Initialise et affiche l'interface graphique pour visualiser l'exécution de
     * l'algorithme de tri.
     * 
     * @param algorithm          L'algorithme de tri à exécuter.
     * @param sizeTab            La taille du tableau à trier.
     * @param disorderPercentage Le pourcentage de désordre initial dans le tableau.
     * @param genType            Le type de générateur de tableau choisi.
     */
    public GUIAlgorithm(Algorithm algorithm, int sizeTab, int disorderPercentage, String genType) {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1250, 700);
        setTitle(algorithm.getName());
        setLocationRelativeTo(null); // Centrer la fenêtre
        setLayout(new BorderLayout());

        this.algorithm = algorithm;
        algorithm.ajoutEcouteur(this);
        this.genType = genType;
        Generator g;
        switch (genType) {
            case "Random generator":
                g = new RandomGenerator(sizeTab, disorderPercentage);
                break;
            case "MissPlacedValue generator":
                g = new MisplacedValueGenerator(sizeTab);
                break;
            case "Reversed generator":
                g = new ReversedGenerator(sizeTab);
                break;
            case "Repeated generator":
                g = new RepeatedGenerator(sizeTab);
                break;

            default:
                g = new RandomGenerator(sizeTab, disorderPercentage);
                break;
        }
        this.tab = g.generate();
        this.algorithmPanel = new BarChart(tab);
        add(algorithmPanel, BorderLayout.CENTER);

        // Configuration des panneaux
        setupDetailPanel();
        setupBottomPanel();

        setVisible(true);
    }

    // Configuration du panneau de détails
    private void setupDetailPanel() {
        detailPanel = new JPanel();
        detailPanel.setLayout(new FlowLayout(FlowLayout.LEFT));

        // Labels pour afficher le nombre de comparaisons et le temps d'exécution
        JLabel nbComparisonText = new JLabel("Current number of comparisons: ");
        nbComparisonLabel = new JLabel("0");
        detailPanel.add(nbComparisonText);
        detailPanel.add(nbComparisonLabel);

        detailPanel.add(Box.createHorizontalStrut(40)); // Espacement horizontal

        JLabel execTimeText = new JLabel("Execution time: ");
        execTimeLabel = new JLabel("0 (s)");
        detailPanel.add(execTimeText);
        detailPanel.add(execTimeLabel);

        add(detailPanel, BorderLayout.NORTH);
        detailPanel.add(Box.createHorizontalStrut(40));
        // Ajout d'un JLabel pour afficher le type de générateur choisi
        JLabel generatorTypeLabel = new JLabel("\tGenerator type: ");
        JLabel generatorTypeValueLabel = new JLabel();
        detailPanel.add(generatorTypeLabel);
        detailPanel.add(generatorTypeValueLabel);

        add(detailPanel, BorderLayout.NORTH);
        generatorTypeValueLabel.setText(genType);
    }

    // Configuration du type de générateur choisi

    // Configuration du panneau inférieur
    private void setupBottomPanel() {
        bottomPanel = new JPanel();
        restart = new JButton("Choose another algorithm");
        restart.addActionListener(this);
        restart.setActionCommand("restart");
        bottomPanel.add(restart);

        start = new JButton("Start Sorting");
        start.addActionListener(this);
        start.setActionCommand("start");
        bottomPanel.add(start);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    // Met à jour le nombre de comparaisons affiché
    public void updateNbComparison(int newValue) {
        this.nbComparison = newValue;
        nbComparisonLabel.setText(String.valueOf(this.nbComparison));
    }

    // Met à jour le temps d'exécution affiché
    public void updateExecTime(double execTime) {
        this.execTime = execTime;
        execTimeLabel.setText(String.valueOf(this.execTime) + " (s)");
    }

    // Gestion des actions des boutons
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == restart) {
            restart();
        }
        if (e.getSource() == start) {
            AlgorithmWorker worker = new AlgorithmWorker(algorithm, tab);
            worker.execute();
            updateNbComparison(algorithm.getNb_comparaison());
            updateExecTime(algorithm.getExec_time());
        }
    }

    // Redémarre l'application
    public void restart() {
        this.dispose();
        new StartPageGUI();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StartPageGUI());
    }

    /**
     * Méthode invoquée lorsqu'un modèle observé est mis à jour.
     * Elle met à jour l'interface graphique pour refléter les changements dans le
     * modèle.
     * 
     * @param source La source qui a déclenché la mise à jour du modèle.
     */
    @Override
    public void modelMisAJour(Object source) {
        updateNbComparison(algorithm.getNb_comparaison());
        updateExecTime(algorithm.getExec_time());
        int[] tab = algorithm.getTab();
        int index1 = algorithm.getIndex1();
        int index2 = algorithm.getIndex2();
        this.algorithmPanel.updateAndRepaint(tab, index1, index2);

        try {
            if (tab.length < 100) {
                // un long sleep pour bien voir les étapes de tri
                Thread.sleep(30);
            } else if (tab.length <= 300) {
                Thread.sleep(1);
            }
            if (tab.length < 600) {
                Thread.sleep(1);
            } else {
                Thread.sleep(1);
            }
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }
    }
}

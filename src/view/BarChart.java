package view;

import javax.swing.*;
import java.awt.*;

/**
 * Panneau graphique représentant un diagramme à barres pour visualiser un
 * tableau d'entiers.
 */
public class BarChart extends JPanel {
    /*
     * Le tableau d'entiers à représenter dans le diagramme.
     */
    private int[] tableau;

    /*
     * L'indice de la première barre à mettre en surbrillance.
     */
    private int index1;

    /*
     * L'indice de la deuxième barre à mettre en surbrillance.
     */
    private int index2;
    private static final Color GRAY_COLOR = Color.LIGHT_GRAY;
    private static final Color RED_COLOR = Color.RED;
    private static final Color BLUE_COLOR = Color.BLUE;

    /**
     * Constructeur de la classe BarChart.
     * 
     * @param tableau Le tableau d'entiers à représenter dans le diagramme.
     */
    public BarChart(int[] tableau) {
        this.tableau = tableau;
        this.index1 = -1;
        this.index2 = -1;
    }

    /**
     * Méthode pour redessiner le panneau avec les barres mises à jour.
     * 
     * @param g L'objet Graphics utilisé pour dessiner les composants.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

    double width = super.getWidth(); // Récupérer la largeur du JPanel
        int height = super.getHeight(); // Récupérer la hauteur du JPanel

        double barWidth = width / tableau.length;

        int maxValue = Integer.MIN_VALUE;
        for (int value : tableau) {
            if (value > maxValue) {
                maxValue = value;
            }
        }

        double scaleFactor = (double) height / maxValue;

        // Dessin des barres en fonction des valeurs du tableau
        for (int i = 0; i < tableau.length; i++) {
            if (i == index1) {
                g2d.setColor(RED_COLOR); // Mettre la première barre en surbrillance en rouge
            } else if (i == index2) {
                g2d.setColor(BLUE_COLOR); // Mettre la deuxième barre en surbrillance en vert
            } else {
                g2d.setColor(GRAY_COLOR); // Barre par défaut en bleu
            }
            int barHeight = (int) (tableau[i] * scaleFactor); // Calcul de la hauteur de la barre
            double x = i * barWidth; // Coordonnée X de la barre
            double y = height - barHeight; // Coordonnée Y de la barre (inverse car le dessin commence en haut)
            g2d.fillRect((int) x, (int) y, (int) barWidth, barHeight); // Dessin de la barre
        }
    }

    /**
     * Méthode pour mettre à jour le tableau et redessiner le panneau avec les
     * barres mises à jour.
     * 
     * @param tableau Le nouveau tableau d'entiers à représenter.
     * @param index1  L'indice de la première barre à mettre en surbrillance.
     * @param index2  L'indice de la deuxième barre à mettre en surbrillance.
     */
    public void updateAndRepaint(int[] tableau, int index1, int index2) {
        this.tableau = tableau;
        this.index1 = index1;
        this.index2 = index2;
        repaint();
    }
}

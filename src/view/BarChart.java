package view;
import javax.swing.*;
import java.awt.*;

public class BarChart extends JPanel {
    private int[] tableau;
    private int index1;
    private int index2;
    private final int width=1250;
    private final int height=600;
    private static final Color BLUE_COLOR = Color.BLUE;
    private static final Color RED_COLOR = Color.RED;
    private static final Color GREEN_COLOR = Color.GREEN;

    public BarChart(int[] tableau) {
        this.tableau = tableau;
        this.index1 = 0;
        this.index2 = 0;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        int barWidth = width / tableau.length;

        int maxValue = Integer.MIN_VALUE;
        for (int value : tableau) {
            if (value > maxValue) {
                maxValue = value;
            }
        }

        double scaleFactor = (double) height / maxValue;

        for (int i = 0; i < tableau.length; i++) {
            if (i == index1) {
                g2d.setColor(RED_COLOR);
            } else if (i == index2) {
                g2d.setColor(GREEN_COLOR);
            } else {
                g2d.setColor(BLUE_COLOR);
            }
            int barHeight = (int) (tableau[i] * scaleFactor);
            int x = i * barWidth;
            int y = height - barHeight;
            g2d.fillRect(x, y, barWidth, barHeight);
        }
    }

    // Méthode pour mettre à jour le tableau et redessiner le panneau
    public void updateAndRepaint(int[] tableau, int index1, int index2) {
    
        this.tableau = tableau;
        this.index1 = index1;
        this.index2 = index2;
        repaint();
    }
}

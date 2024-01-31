package view;

import javax.swing.*;
import java.awt.*;


public class BarChart extends JPanel {
    public int[] tableau;
    public int index1;
    public int index2;
    public int width = 400;
    public int height = 300;

    public BarChart(int [] tab,int width,int height) {
        this.tableau = tab;
        this.index1=0;
        this.index2=0;
        this.width=width;
        this.height=height;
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

        g2d.setColor(Color.BLUE);
        for (int i = 0; i < tableau.length; i++) {
            if(i==index1){
                g2d.setColor(Color.RED);
            }else if(i==index2){
                g2d.setColor(Color.GREEN);
            }else{
                g2d.setColor(Color.BLUE);
            }
            int barHeight = (int) (tableau[i] * scaleFactor);
            int x = i * barWidth;
            int y = height - barHeight;
            g2d.fillRect(x, y, barWidth, barHeight);
        }
    }

    // Méthode pour mettre à jour le tableau et redessiner le panneau
    public void updateAndRepaint(int [] tab,int index1,int index2) {
        this.tableau = tab;
        this.index1=index1;
        this.index2=index2;
        paintComponent(getComponentGraphics(getGraphics()));
        //repaint();
    }
}

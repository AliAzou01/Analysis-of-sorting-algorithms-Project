package view;

import javax.swing.*;

import algorithms.Algorithm;
import generators.Random_Generator;
import utils.EcouteurModele;

import java.awt.*;
import java.awt.event.*;

public class GUIAlgorithm extends JFrame implements ActionListener, EcouteurModele  {
    private BarChart algorithmPanel;
    private JPanel bottomPanel;
    private JButton restart,start;

    private Algorithm algorithm;
    private int []tab;

    public GUIAlgorithm (Algorithm algorithm,int sizeTab,int disorderPercentage) {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        setSize(1250, 1000);
        setTitle(algorithm.getName());
        setLocationRelativeTo(this);
        setLayout(new BorderLayout());
        setLocationRelativeTo(this);

        this.algorithm = algorithm;
        algorithm.ajoutEcouteur(this);
        
        
        Random_Generator g=new Random_Generator(sizeTab, disorderPercentage);
        this.tab=g.swap_random();
        this.algorithmPanel = new BarChart(tab);
        add(algorithmPanel,BorderLayout.CENTER);
        JPanel mainPanel = new JPanel();
        mainPanel.add(algorithmPanel);
        mainPanel.setLayout(new GridLayout(1, 1));

        
        bottomPanel = new JPanel();
        add(bottomPanel,BorderLayout.SOUTH);
        
        restart = new JButton("Choose another algorithm");
        bottomPanel.add(restart);
        restart.addActionListener(this);
        restart.setActionCommand("restart");
        
        start = new JButton("Start Sorting");
        bottomPanel.add(start);
        start.addActionListener(this);
        start.setActionCommand("start");
        
        add(mainPanel,BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == restart) {
            restart();
        }
        if (e.getSource() == start) {
            AlgorithmWorker worker = new AlgorithmWorker(algorithm, tab);
            worker.execute();

        }
    }  

    public void restart() {
        this.dispose();
        new StartPageGUI();
    }

    public static void main(String[] args) {
        new StartPageGUI();
    }

    @Override
    public void modelMisAJour(Object source) {
        int [] tab=algorithm.getTab();
        int index1=algorithm.getIndex1();
        int index2=algorithm.getIndex2();
        this.algorithmPanel.updateAndRepaint(tab,index1,index2);
        System.out.println("--------------------------");
        try{
            if (tab.length<100) {
                Thread.sleep(20);
            }else if(tab.length<=300){
                Thread.sleep(50);
            }else if(tab.length<600){
                Thread.sleep(50);
            }else{
                Thread.sleep(10);
            }
        }catch (Exception e) {
            // TODO: handle exception
        }
    }
}

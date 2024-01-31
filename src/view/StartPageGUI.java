package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import model.Algorithm;
import model.MergeSort;

public class StartPageGUI extends JFrame implements ActionListener {
    private static final int BUTTON_WIDTH = 200;
    private static final int BUTTON_HEIGHT = 100;

    private JButton mergeSort, insertionSort,bubbleSort,SelectionSort;
    private JLabel label;
    private JTextField sizeTabTextF;
    private JTextField disorderPercentageTextF;

    public StartPageGUI() {
        createAndShowGUI();
    }

    private void createAndShowGUI() {
        setSize(800, 500);
        setTitle("Algorithms");
        setLocationRelativeTo(this);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        Font font = new Font("Calibri", Font.PLAIN, 20);
        
        label = new JLabel("Please choose the algorithm you want to visualize the execution of");
        label.setFont(font);

        JPanel labelPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        labelPanel.add(label);

        mergeSort = createButton("MergeSort", font);
        mergeSort.setActionCommand("MergeSort");

        insertionSort = createButton("InsertionSort", font);
        insertionSort.setActionCommand("InsertionSort");
        
        JLabel sizeTabTextFTitle = new JLabel("Enter la taille de tableau:");
        JLabel disorderPercentageTextFTitle = new JLabel("Enter le percentage de désorde:");
        sizeTabTextF = new JTextField(10);
        sizeTabTextF.setFont(font);
        disorderPercentageTextF = new JTextField(10);
        disorderPercentageTextF.setFont(font);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(mergeSort);
        buttonPanel.add(insertionSort);

        JPanel detail = new JPanel();
        detail.add(sizeTabTextFTitle);
        detail.add(sizeTabTextF);
        detail.add(disorderPercentageTextFTitle);
        detail.add(disorderPercentageTextF);
       

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.add(Box.createVerticalGlue());
        mainPanel.add(labelPanel);
        mainPanel.add(Box.createVerticalStrut(20)); 
        mainPanel.add(buttonPanel);
        mainPanel.add(Box.createVerticalGlue());
        mainPanel.add(Box.createVerticalStrut(20)); 
        mainPanel.add(detail);
        mainPanel.add(Box.createVerticalGlue());




        getContentPane().add(mainPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    private JButton createButton(String text, Font font) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(BUTTON_WIDTH, BUTTON_HEIGHT));
        button.addActionListener(this);
        button.setBackground(Color.white);
        button.setFont(font);
        return button;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Algorithm algorithm=null;
        int sizeTab;
        int disorderPercentage;
        switch (e.getActionCommand()) {
            case "MergeSort":
                algorithm = new MergeSort ();
            break;
            case "InsertionSort":
                //algorithm = new InsertionSort();
            break;
            case "BubbleSort":
                //algorithm = new BubbleSort() ;
                break;
            case "SelectionSort":
                //algorithm = new SelectionSort() ;
            break;
            default:
                throw new IllegalStateException("Unexpected value: " + e.getActionCommand());
        }
        sizeTab =Integer.parseInt(sizeTabTextF.getText());
        disorderPercentage = Integer.parseInt(disorderPercentageTextF.getText());
        System.out.println(sizeTab+" , "+disorderPercentage);

        this.dispose();
        GUIAlgorithm window = new GUIAlgorithm(algorithm,sizeTab,disorderPercentage);
        window.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StartPageGUI());
    }
}


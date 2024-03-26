package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import model.algorithms.*;

/**
 * Cette classe représente l'interface graphique de la page de démarrage de l'application.
 * Elle permet à l'utilisateur de choisir un algorithme de tri ainsi que d'autres paramètres pour visualiser son exécution.
 */
public class StartPageGUI extends JFrame implements ActionListener {
    private static final int BUTTON_WIDTH = 150;
    private static final int BUTTON_HEIGHT = 50;
    private static final String MERGE_SORT = "MergeSort";
    private static final String INSERTION_SORT = "InsertionSort";
    private static final String BUBBLE_SORT = "BubbleSort";
    private static final String SELECTION_SORT = "SelectionSort";
    private static final String SHELL_SORT = "ShellSort";
    private static final String QUICK_SORT = "QuickSort";
    private static final String HEAP_SORT="HeapSort";
    private static final String COCKTAIL_SORT="CocktailSort";
    private static final String COUNT_SORT="CountSort";
    private static final String COMB_SORT="CombSort";
    private static final String RADIX_SORT="RadixSort";
    private static final String[] GENERATOR_TYPES = {"Random generator", "MissPlacedValue generator", "Reversed generator", "Repeated generator"};

    private JButton mergeSortButton, insertionSortButton, bubbleSortButton, selectionSortButton, shellSortButton, quickSortButton,heapSortButton,cocktailSortButton,countSortButton,combSortButton,radixSortButton;
    private JLabel label, generatorLabel;
    private JTextField sizeTextField, disorderPercentageTextField;
    private JComboBox<String> generatorComboBox;

    /**
     * Constructeur de la classe StartPageGUI.
     * Initialise et affiche l'interface graphique.
     */
    public StartPageGUI() {
        createAndShowGUI();
    }

   /**
     * Méthode pour créer et afficher l'interface graphique.
     */
    private void createAndShowGUI() {
        setSize(1000, 600);
        setTitle("Algorithms");
        setLocationRelativeTo(this);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        Font font = new Font("Calibri", Font.PLAIN, 15);

        label = new JLabel("Please choose the algorithm you want to visualize the execution of");
        label.setFont(font);

        JPanel labelPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        labelPanel.add(label);

        mergeSortButton = createButton(MERGE_SORT, font);
        insertionSortButton = createButton(INSERTION_SORT, font);
        bubbleSortButton = createButton(BUBBLE_SORT, font);
        selectionSortButton = createButton(SELECTION_SORT, font);
        shellSortButton = createButton(SHELL_SORT, font);
        quickSortButton = createButton(QUICK_SORT, font);
        heapSortButton=createButton(HEAP_SORT, font);
        cocktailSortButton=createButton(COCKTAIL_SORT, font);
        countSortButton=createButton(COUNT_SORT, font);
        combSortButton=createButton(COMB_SORT, font);
        radixSortButton=createButton(RADIX_SORT, font);

        generatorLabel = new JLabel("Select generator type:");
        generatorComboBox = new JComboBox<>(GENERATOR_TYPES);
        generatorComboBox.setFont(font);

        JLabel sizeLabel = new JLabel("Enter the size of the table:");
        JLabel disorderPercentageLabel = new JLabel("Enter the percentage of disorder:");
        sizeTextField = new JTextField(10);
        sizeTextField.setFont(font);
        disorderPercentageTextField = new JTextField(10);
        disorderPercentageTextField.setFont(font);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(mergeSortButton);
        buttonPanel.add(insertionSortButton);
        buttonPanel.add(bubbleSortButton);
        buttonPanel.add(selectionSortButton);
        buttonPanel.add(shellSortButton);
        buttonPanel.add(quickSortButton);
        buttonPanel.add(heapSortButton);
        buttonPanel.add(cocktailSortButton);
        buttonPanel.add(countSortButton);
        buttonPanel.add(combSortButton);
        buttonPanel.add(radixSortButton);

        JPanel generatorPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        generatorPanel.add(generatorLabel);
        generatorPanel.add(generatorComboBox);

        JPanel detailPanel = new JPanel();
        detailPanel.add(sizeLabel);
        detailPanel.add(sizeTextField);
        detailPanel.add(disorderPercentageLabel);
        detailPanel.add(disorderPercentageTextField);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.add(Box.createVerticalGlue());
        mainPanel.add(labelPanel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(buttonPanel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(generatorPanel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(detailPanel);
        mainPanel.add(Box.createVerticalGlue());

        getContentPane().add(mainPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    /**
     * Méthode pour créer un bouton avec un texte donné et une police spécifiée.
     * 
     * @param text Le texte du bouton.
     * @param font La police du bouton.
     * @return Le bouton créé.
     */
    private JButton createButton(String text, Font font) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(BUTTON_WIDTH, BUTTON_HEIGHT));
        button.addActionListener(this);
        button.setBackground(Color.white);
        button.setFont(font);
        return button;
    }

    /**
     * Méthode appelée lorsqu'un bouton est cliqué.
     * Elle gère les actions en fonction du bouton cliqué.
     * 
     * @param e L'événement ActionEvent déclenché par le clic sur un bouton.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        Algorithm algorithm = null;
        int sizeTab;
        int disorderPercentage;
        String generatorType = (String) generatorComboBox.getSelectedItem();
        switch (e.getActionCommand()) {
            case MERGE_SORT:
                algorithm = new MergeSort();
                break;
            case INSERTION_SORT:
                algorithm = new InsertionSort();
                break;
            case BUBBLE_SORT:
                algorithm = new BubbleSort();
                break;
            case SELECTION_SORT:
                algorithm = new SelectionSort();
                break;
            case SHELL_SORT:
                algorithm = new ShellSort();
                break;
            case QUICK_SORT:
                algorithm = new QuickSort();
                break;
            case HEAP_SORT:
                algorithm=new HeapSort();
                break;
            case COCKTAIL_SORT:
                algorithm=new CocktailSort();
                break;
            case COUNT_SORT:
                algorithm=new CountSort();
                break;
            case COMB_SORT:
                algorithm=new CombSort();
                break;
            case RADIX_SORT:
                algorithm=new RadixSort();
                break;
            default:
                throw new IllegalStateException("Unexpected value: " + e.getActionCommand());
        }
        try {
            sizeTab = Integer.parseInt(sizeTextField.getText());
            disorderPercentage = Integer.parseInt(disorderPercentageTextField.getText());
            if (sizeTab <= 0 || disorderPercentage < 0 || disorderPercentage > 100) {
                throw new NumberFormatException();
            }
            dispose();
            // Pass generatorType to GUIAlgorithm constructor
            GUIAlgorithm window = new GUIAlgorithm(algorithm, sizeTab, disorderPercentage, generatorType);
            window.setVisible(true);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid integer values for size and percentage.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
   /**
     * Méthode principale démarrant l'application Swing.
     * 
     * @param args Les arguments de la ligne de commande (non utilisés).
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(StartPageGUI::new);
    }
}

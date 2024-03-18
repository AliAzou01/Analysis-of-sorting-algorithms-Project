package model;
import java.util.ArrayList;
import model.algorithms.*;
import model.generators.*;
public class Main{

    public static void main(String[] args) {

        // Vérifier s'il y a suffisamment d'arguments
        if (args.length < 2) {
            System.out.println("Usage: java Main <size> <disorder_percentage>");
            return;
        }

        SelectionSort selection = new SelectionSort();
        BubbleSort bubble = new BubbleSort();
        MergeSort mergeSort = new MergeSort();
        InsertionSort insertionSort = new InsertionSort();
        ArrayList<Algorithm> algos = new ArrayList<>();
        algos.add(selection);
        algos.add(bubble);
        algos.add(mergeSort);
        algos.add(insertionSort);
        

        
        int size = Integer.parseInt(args[0]);
        int disorder_percentage = Integer.parseInt(args[1]);

        RandomGenerator gen = new RandomGenerator(size,disorder_percentage);

        int[] tab = gen.generate();
        selection.sort(tab);
        
        for (Algorithm a : algos) {
            a.sort(tab);
            // Imprimer les informations au format CSV
            System.out.println(a.getName() + "\t" + gen.getTab().length + "\t" + gen.getDisorderPercentage() + "\t\t\t" + a.getExec_time() + "\t" + a.getNb_comparaison());
        }

        

    }

}

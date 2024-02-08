import java.util.ArrayList;
import algorithms.*;
import generators.*;

public class Main{

    public static void main(String[] args) {


        //System.out.println("Algorithme\tTaille\tTempsPris\tNbInstructions");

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

        Random_Generator_Optimised gen = new Random_Generator_Optimised(size,disorder_percentage);

        int[] tab = gen.swap_random();
        selection.sort(tab);
        
        for (Algorithm a : algos) {
            a.sort(tab);
            // Imprimer les informations au format CSV
            System.out.println(a.getName() + "\t" + gen.getSize() + "\t" + gen.getDisorder_percentage() + "\t\t\t" + a.getExec_time() + "\t" + a.getNb_comparaison());
        }

        

    }

}

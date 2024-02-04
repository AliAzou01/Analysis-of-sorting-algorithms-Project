import java.util.ArrayList;

import algorithms.*;

public class Main {

    public static void main(String[] args) {

        SelectionSort selection = new SelectionSort();
        BubbleSort bubble = new BubbleSort();
        MergeSort merge= new MergeSort();
        InsertionSort insert = new InsertionSort();
        ArrayList<Algorithm> algos = new ArrayList<>();
        algos.add(selection);
        algos.add(bubble);
        algos.add(merge);
        algos.add(insert);

        
       
        

        // Random_Generator_optimised gen = new Random_Generator_optimised(100000,56);

        // int[] tab = gen.swap_random();
        
        // for (Algorithm a : algos) {
        //     System.out.println(tab.length);
        //     a.sort(tab);
        //     System.out.println(a.getName());
        //     System.out.println("\n\nLaunching \"" + a.getName() + "\" algorithm on array with:\n-Size: "
        //         + gen.getSize() + "\n-Disorder percentage: " + gen.getDisorder_percentage()
        //         + "%\n-Real disorder percentage: "+gen.getReal_percentage()+"%\n\t\t===============\n-Accomplished in: " + a.getExec_time()
        //         + "s\n-Number of comparaisons: " + a.getNb_comparaison());
        // }

        

    }

}

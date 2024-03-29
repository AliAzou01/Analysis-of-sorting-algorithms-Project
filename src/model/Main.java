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
        HeapSort heapSort = new HeapSort();
        CombSort combSort = new CombSort();
        QuickSort quickSort = new QuickSort();
        ShellSort shellSort = new ShellSort();
        RadixSort radixSort = new RadixSort();
        CocktailSort cocktailSort = new CocktailSort();
        CountSort countSort=new CountSort();
        ArrayList<Algorithm> algos = new ArrayList<>();
        algos.add(selection);
        algos.add(bubble);
        algos.add(mergeSort);
        algos.add(insertionSort);
        algos.add(heapSort);
        algos.add(combSort);
        algos.add(shellSort);
        algos.add(radixSort);
        algos.add(cocktailSort);
        algos.add(countSort);
        algos.add(quickSort);
        
        int size = Integer.parseInt(args[0]);
        int disorder_percentage = Integer.parseInt(args[1]);

        String genChoosed = args[2];
        Generator gen =null;
        switch (genChoosed) {
            case "RandomGenerator":
            gen = new RandomGenerator(size,disorder_percentage);
                break;
            case "RepeatedGenerator":
            gen = new RepeatedGenerator(size);
                break;
            case "ReversedGenerator":
            gen = new ReversedGenerator(size);
                break;
            case "MisplacedValueGenerator":
            gen = new MisplacedValueGenerator(size);
                break;
            default:
            System.out.println("Unknown generator type: " + genChoosed);
                break;
        }
        

        int[] tab = gen.generate();
        selection.sort(tab);
        
        for (Algorithm a : algos) {
            a.sort(tab);
            // Imprimer les informations au format CSV
            System.out.println(a.getName() + "\t" + gen.getTab().length + "\t" + gen.getDisorderPercentage() + "\t\t\t" + a.getExec_time() + "\t" + a.getNb_comparaison()+ "\t"+genChoosed);
        }
    }

}

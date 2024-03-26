package model.algorithms;
import java.util.Random;

public class QuickSort extends Algorithm {
    private Random rand;

    public QuickSort() {
        super("QuickSort");
        rand = new Random();
    }

    //methode de tri quick
    public int[] sort(int[] tab) {
        int n = tab.length;
        int[] res = new int[tab.length];

        for (int i = 0; i < res.length; i++) {
            res[i] = tab[i];
        }
        super.setTab(res);

        long begin = System.nanoTime();
        quickSort(res, 0, n - 1);
        long end = System.nanoTime();

        super.setExec_time((end - begin) / (long)1e9);

        return res;
    }

    private void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            // selctionner  un  pivot aléatoire
            int randomIndex = rand.nextInt(high - low + 1) + low;
            swap(arr, randomIndex, high);

            int pi = partition(arr, low, high);

            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                swap(arr, i, j);
            }
            super.setNb_comparaison(super.getNb_comparaison() + 1);
        }

        swap(arr, i + 1, high); //placer le pivot à sa position correcte dans le tab

        super.setIndex1(i + 1);
        super.setIndex2(high);
        super.setTab(arr);

        return i + 1;
    }

    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        super.setIndex1(i);
        super.setIndex2(j);
        super.setTab(arr);
    }
}

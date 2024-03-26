package model.algorithms;

import java.util.Random;

/**
 * Classe implémente l'algorithme de tri Quick Sort.
 */
public class QuickSort extends Algorithm {
    private Random rand;

    public QuickSort() {
        super("QuickSort");
        rand = new Random();
    }

    /**
     * Trie le tableau donné en utilisant l'algorithme de tri Quick Sort.
     * 
     * @param tab Le tableau à trier.
     * @return Le tableau trié.
     */
    public int[] sort(int[] tab) {
        super.setNb_comparaison(0);
        int n = tab.length;
        int[] res = new int[tab.length];

        for (int i = 0; i < res.length; i++) {
            res[i] = tab[i];
        }
        super.setTab(res);

        long begin = System.nanoTime();
        quickSort(res, 0, n - 1);
        long end = System.nanoTime();

        super.setExec_time((end - begin) / (long) 1e9);

        return res;
    }

    /**
     * Trie une partie spécifique du tableau en utilisant l'algorithme de tri Quick
     * Sort récursif.
     * 
     * @param arr  Le tableau à trier.
     * @param low  L'indice de début de la partie à trier.
     * @param high L'indice de fin de la partie à trier.
     */
    private void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            // selctionner un pivot aléatoire
            int randomIndex = rand.nextInt(high - low + 1) + low;
            swap(arr, randomIndex, high);

            int pi = partition(arr, low, high);

            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    /**
     * Partionne le tableau en utilisant le dernier élément comme pivot.
     * 
     * @param arr  Le tableau à partitionner.
     * @param low  L'indice de début de la partition.
     * @param high L'indice de fin de la partition.
     * @return L'indice de pivot.
     */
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

        swap(arr, i + 1, high); // placer le pivot à sa position correcte dans le tab

        super.setIndex1(i + 1);
        super.setIndex2(high);
        super.setTab(arr);

        return i + 1;
    }

    /**
     * Échange les éléments d'indice i et j dans le tableau.
     * 
     * @param arr Le tableau dans lequel effectuer l'échange.
     * @param i   Indice du premier élément à échanger.
     * @param j   Indice du deuxième élément à échanger.
     */
    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        super.setIndex1(i);
        super.setIndex2(j);
        super.setTab(arr);
    }
}

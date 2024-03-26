package model.algorithms;

import java.util.Arrays;

/**
 * Classe implémente l'algorithme de tri par base (Radix Sort).
 */
public class RadixSort extends Algorithm {

    public RadixSort() {
        super("RadixSort");
    }

    public String getName() {
        return super.getName();
    }

    public long getNb_comparaison() {
        return super.getNb_comparaison();
    }

    public long getExec_time() {
        return super.getExec_time();
    }

    /**
     * Trie le tableau donné en utilisant l'algorithme de tri par base (Radix Sort).
     * 
     * @param tab Le tableau à trier.
     * @return Le tableau trié.
     */
    @Override
    public int[] sort(int tab[]) {
        super.setNb_comparaison(0);
        long begin = System.nanoTime();

        int size = tab.length;
        int[] res = Arrays.copyOf(tab, size);

        // trouver la valeur maximale dans le tableau
        int m = res[0];
        for (int i = 1; i < size; i++) {
            if (res[i] > m) {
                m = res[i];
            }
        }

        // parcourir les chiffres en commencant par les unités jusqu aux chiffres les
        // plus élevés
        // exp cest le chiffre en cours
        for (int exp = 1; m / exp > 0; exp *= 10) {
            countSort(res, size, exp);
        }

        long end = System.nanoTime();
        super.setExec_time((end - begin) / (long) 1e9);
        super.setTab(res);
        return res;
    }

    /**
     * Trie le tableau selon le chiffre actuel (exp) en utilisant le tri par
     * dénombrement.
     * 
     * @param arr Le tableau à trier.
     * @param n   La taille du tableau.
     * @param exp Le chiffre à considérer pour le tri.
     */
    private void countSort(int arr[], int n, int exp) {
        int output[] = new int[n]; // tab de sortie
        int i;
        int count[] = new int[10];
        Arrays.fill(count, 0);

        // Store count of occurrences in count[]
        for (i = 0; i < n; i++) {
            count[(arr[i] / exp) % 10]++;
        }

        // maj le tab de count pour indiquer la position finale de chaque chiffre dans
        // le tab de sortie
        for (i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        // tab finale
        for (i = n - 1; i >= 0; i--) {
            output[count[(arr[i] / exp) % 10] - 1] = arr[i];
            count[(arr[i] / exp) % 10]--;
        }

        for (i = 0; i < n; i++) {
            arr[i] = output[i];
            super.setTab(arr);
            super.setNb_comparaison(super.getNb_comparaison() + 1);
        }
    }
}

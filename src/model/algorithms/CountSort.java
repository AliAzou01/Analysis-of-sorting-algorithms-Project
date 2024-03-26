package model.algorithms;

/**
 * Classe implémente l'algorithme de tri Count Sort.
 */
public class CountSort extends Algorithm {

    public CountSort() {
        super("CountSort");
    }

    public String getName() {
        return super.getName();
    }

    public long getNb_comparison() {
        return super.getNb_comparaison();
    }

    /**
     * Trie le tableau donné en utilisant l'algorithme de tri Count Sort.
     * 
     * @param tab Le tableau à trier.
     * @return Le tableau trié.
     */
    @Override
    public int[] sort(int tab[]) {
        super.setNb_comparaison(0);
        long begin = System.nanoTime();

        int size = tab.length;
        int M = 0;
        int[] res = new int[size];

        for (int i = 0; i < res.length; i++) {
            res[i] = tab[i];
        }

        // pr trouver la valeur maximale dans le tab
        for (int i = 0; i < size; i++) {
            M = Math.max(M, tab[i]);
        }
        super.setTab(res);
        // on initialise un tableau pour compter les occurrences de chaque élément
        int[] countArray = new int[M + 1];

        // compter les occ de chaque element
        for (int i = 0; i < size; i++) {
            countArray[tab[i]]++;
        }

        // màj le tab de comptage pour avoir les positions finales des éléments
        for (int i = 1; i <= M; i++) {
            countArray[i] += countArray[i - 1];
        }

        // placer les éléments dans le tableau de sortie
        for (int i = size - 1; i >= 0; i--) {
            res[countArray[tab[i]] - 1] = tab[i];
            countArray[tab[i]]--;
            super.setIndex1(i);
            super.setTab(res);
        }

        long end = System.nanoTime();
        super.setExec_time((end - begin) / (long) 1e9);

        return res;
    }
}

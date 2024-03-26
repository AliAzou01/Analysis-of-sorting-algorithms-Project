package model.algorithms;

/**
 * Classe implémente l'algorithme de tri par sélection (Selection Sort).
 */
public class SelectionSort extends Algorithm {

    public String getName() {
        return super.getName();
    }

    public long getNb_comparaison() {
        return super.getNb_comparaison();
    }

    public SelectionSort() {
        super("SelectionSort");
    }

    /**
     * Trie le tableau donné en utilisant l'algorithme de tri par sélection
     * (Selection Sort).
     * 
     * @param tab Le tableau à trier.
     * @return Le tableau trié.
     */
    @Override
    public int[] sort(int tab[]) {
        super.setNb_comparaison(0);
        long begin = System.nanoTime();
        int[] res = new int[tab.length];
        for (int i = 0; i < res.length; i++) {
            res[i] = tab[i];
        }
        super.setTab(res);
        int size = tab.length;
        // parcourir le tab pour selectionner le min a chq iteration
        for (int i = 0; i < size - 1; i++) {
            int min_idx = i;
            for (int j = i + 1; j < size; j++) {
                super.setNb_comparaison(super.getNb_comparaison() + 1);
                if (res[j] < res[min_idx]) {
                    min_idx = j;
                    super.setIndex2(min_idx);
                }
            }
            super.setIndex1(min_idx);

            int tmp = res[min_idx];
            res[min_idx] = res[i];
            res[i] = tmp;
            super.setTab(res);
        }
        long end = System.nanoTime();
        super.setExec_time((end - begin) / (long) 1e9);
        return res;
    }

    public long getExec_time() {
        return super.getExec_time();
    }

}
package model.algorithms;

/**
 * Classe implémente l'algorithme de tri Insertion Sort.
 */
public class InsertionSort extends Algorithm {

    public InsertionSort() {
        super("InsertionSort");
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
     * Trie le tableau donné en utilisant l'algorithme de tri Insertion Sort.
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

        for (int j = 1; j < n; j++) {
            int key = res[j];
            int i = j - 1;

            // deplacer les elem du tab qui songt plus grand que la cle
            while (i >= 0 && res[i] > key) {
                res[i + 1] = res[i];
                i--;
                super.setNb_comparaison(super.getNb_comparaison() + 1);
                setIndex1(i);
            }

            res[i + 1] = key;
            setTab(res);
        }
        long end = System.nanoTime();

        super.setExec_time((end - begin) / (long) 1e9);

        return res;
    }

}

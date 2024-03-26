package model.algorithms;

/**
 * Classe implémente l'algorithme de tri Shell Sort.
 */
public class ShellSort extends Algorithm {

    public ShellSort() {
        super("ShellSort");
    }

    public String getName() {
        return super.getName();
    }

    public long getNb_comparison() {
        return super.getNb_comparaison();
    }

    /**
     * Trie le tableau donné en utilisant l'algorithme de tri Shell Sort.
     * 
     * @param tab Le tableau à trier.
     * @return Le tableau trié.
     */
    @Override
    public int[] sort(int tab[]) {
        super.setNb_comparaison(0);
        long begin = System.nanoTime();
        int size = tab.length;

        int[] res = new int[size];
        for (int i = 0; i < res.length; i++) {
            res[i] = tab[i];
        }

        super.setTab(res);

        int h = 1;
        while (h < size / 3) {
            h = 3 * h + 1;
        }

        while (h >= 1) {
            // parcourir le tableau avec l'intervalle actuel
            for (int i = h; i < size; i++) {
                int tmp = res[i];
                int j;

                for (j = i; j >= h; j -= h) {
                    super.setNb_comparaison(super.getNb_comparaison() + 1);

                    if (res[j - h] > tmp) {
                        // permutation
                        res[j] = res[j - h];
                        super.setIndex1(j - h);
                        super.setIndex2(j);
                        super.setTab(res);
                    } else {
                        break;
                    }

                }

                res[j] = tmp;

            }
            h /= 3; // reduire lintervalle

        }

        long end = System.nanoTime();
        super.setExec_time((end - begin) / (long) 1e9);
        return res; // tab trié
    }
}

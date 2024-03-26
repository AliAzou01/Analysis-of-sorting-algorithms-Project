package model.algorithms;

/**
 * Classe implémente l'algorithme de tri Comb Sort.
 */
public class CombSort extends Algorithm {

    public CombSort() {
        super("CombSort");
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
     * Trie le tableau donné en utilisant l'algorithme de tri Comb Sort.
     * 
     * @param tab Le tableau à trier.
     * @return Le tableau trié.
     */
    @Override
    public int[] sort(int[] tab) {
        super.setNb_comparaison(0);
        super.setTab(tab);
        int n = tab.length;
        int gap = n; // espacement(gap)
        boolean swapped = true;
        long begin = System.nanoTime();

        while (gap != 1 || swapped) {
            gap = getNextGap(gap); // calculer le prochain gap
            swapped = false;
            // parcourir avec le gap actuel
            for (int i = 0; i < n - gap; i++) {
                if (tab[i] > tab[i + gap]) {
                    int temp = tab[i];
                    tab[i] = tab[i + gap];
                    tab[i + gap] = temp;
                    swapped = true;

                    // Mise à jour des informations
                    super.setIndex1(i);
                    super.setIndex2(i + gap);
                    super.setTab(tab);
                    super.setNb_comparaison(super.getNb_comparaison() + 1);
                }
            }
        }

        long end = System.nanoTime();
        super.setExec_time((end - begin) / (long) 1e9);
        return tab;
    }

    /**
     * Calcule le prochain espacement (gap) pour l'algorithme Comb Sort.
     * 
     * @param gap L'espacement actuel.
     * @return Le prochain espacement.
     */
    private int getNextGap(int gap) {
        gap = (gap * 10) / 13;
        // le choix de diviser par 13 est le resultat d'experimentation visant à trouver
        // une valeur qui fonctionnz bien dans le tri des donnees
        if (gap < 1)
            return 1;
        return gap;
    }
}

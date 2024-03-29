package model.algorithms;

/**
 * Classe implémente l'algorithme de tri Cocktail (ou shaker sort).
 */
public class CocktailSort extends Algorithm {

    public CocktailSort() {
        super("CocktailSort");
    }

    public String getName() {
        return super.getName();
    }

    public long getNb_comparison() {
        return super.getNb_comparaison();
    }

    /**
     * Trie le tableau donné en utilisant l'algorithme de tri Cocktail.
     * 
     * @param tab Le tableau à trier.
     * @return Le tableau trié.
     */
    @Override
    public int[] sort(int tab[]) {
        super.setNb_comparaison(0);
        double begin = System.nanoTime();
        int size = tab.length;

        // pour stocker les résultats triés
        int[] res = new int[size];
        for (int i = 0; i < res.length; i++) {
            res[i] = tab[i];
        }
        super.setTab(res);

        int i, j, tmp;
        boolean swapped;
        for (i = 0; i < size - 1; i++) {
            swapped = false;
            // vers la droite eme principe que tri a bulle
            for (j = 0; j < size - i - 1; j++) {
                if (res[j] > res[j + 1]) {

                    tmp = res[j];
                    res[j] = res[j + 1];
                    res[j + 1] = tmp;
                    swapped = true;
                    super.setIndex1(j);
                    super.setIndex2(j + 1);
                    super.setTab(res);
                    super.setNb_comparaison(super.getNb_comparaison() + 1);
                }
                super.setNb_comparaison(super.getNb_comparaison() + 1);
            }

            if (!swapped)
                break;

            swapped = false;
            // vers la gauche
            for (j = size - i - 2; j >= 0; j--) {
                if (res[j] > res[j + 1]) {

                    tmp = res[j];
                    res[j] = res[j + 1];
                    res[j + 1] = tmp;
                    swapped = true;
                    super.setIndex1(j);
                    super.setIndex2(j + 1);
                    super.setTab(res);
                    super.setNb_comparaison(super.getNb_comparaison() + 1);
                }
                super.setNb_comparaison(super.getNb_comparaison() + 1);
            }

            if (!swapped)
                break;
        }
        double end = System.nanoTime();
        super.setExec_time((end - begin) / 1e9);
        return res;
    }
}

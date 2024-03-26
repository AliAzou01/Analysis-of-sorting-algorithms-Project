package model.algorithms;

/**
 * Classe implémente l'algorithme de tri Heap Sort.
 */
public class HeapSort extends Algorithm {

    public HeapSort() {
        super("HeapSort");
    }

    public String getName() {
        return super.getName();
    }

    public long getNb_comparison() {
        return super.getNb_comparaison();
    }

    /**
     * Trie le tableau donné en utilisant l'algorithme de tri Heap Sort.
     * 
     * @param tab Le tableau à trier.
     * @return Le tableau trié.
     */
    //la methode de tri heap
    @Override
    public int[] sort(int tab[]) {
        super.setNb_comparaison(0);
        long begin = System.nanoTime();
        int size = tab.length;
        
        //copie le tableau
        int[] res = new int[size];
        for (int i = 0; i < res.length; i++) {
            res[i] = tab[i];
        }
        super.setTab(res);

        super.setNb_comparaison(0);
        //construire le tas
        for (int i = size / 2 - 1; i >= 0; i--) {
            heap(res, size, i);
        }

        //extraction des éléments du tas un par un
        for (int i = size - 1; i > 0; i--) {
            // echange la racine avec le dernier
            int temp = res[0];
            res[0] = res[i];
            res[i] = temp;
            super.setIndex1(0);
            super.setIndex2(i);
            super.setTab(res);

            //reduire le tas
            heap(res, i, 0);
        }

        long end = System.nanoTime();
        super.setExec_time((end - begin) / (long)1e9);
        return res;
    }
    
    /**
     * Maintient la propriété du tas pour un sous-arbre enraciné à l'index 'i'.
     * 
     * @param arr Le tableau à trier.
     * @param N La taille du tas.
     * @param i L'index du nœud actuel.
     */
    void heap(int arr[], int N, int i) {
        int largest = i;
        int l = 2 * i + 1;
        int r = 2 * i + 2;

        if (l < N) {
            super.setNb_comparaison(super.getNb_comparaison() + 1); 
            if (arr[l] > arr[largest])
                largest = l;
        }

        if (r < N) {
            super.setNb_comparaison(super.getNb_comparaison() + 1); 
            if (arr[r] > arr[largest])
                largest = r;
        }

        //si le noeud parent nest pas le plus grand, 
        //on echange avec le plus grand enfant
        if (largest != i) {
            int swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;
            heap(arr, N, largest);
        }
    }

    
}

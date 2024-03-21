package model.algorithms;

public class QuickSort extends Algorithm {

    public QuickSort() {
        super("QuickSort");
    }

    public String getName() {
        return super.getName();
    }

    public int getNb_comparaison() {
        return super.getNb_comparaison();
    }                                                                 

    public double getExec_time() {
        return super.getExec_time();
    }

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

        super.setExec_time((end - begin) / 1e9);

        return res;
    }

    private void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);

            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = (low - 1);
    
        for (int j = low; j <= high - 1; j++) {
            if (arr[j] < pivot) {
                i++;
                swap(arr, i, j);
            }
            super.setNb_comparaison(super.getNb_comparaison() + 1);
        }
    
        swap(arr, i + 1, high);
        // Mettez à jour les indices uniquement lors de l'échange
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

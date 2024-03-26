package model.algorithms;

public class MergeSort extends Algorithm {

    protected int[] tab;

    public MergeSort() {
        super("MergeSort");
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

    //methode de tri fusion
    public int[] sort(int[] tab) {
        this.tab = new int[tab.length];
        for (int i = 0; i < tab.length; i++) {
            this.tab[i] = tab[i];
        }
        super.setTab(tab);
        int start = 0;
        int end = this.tab.length - 1;
        long beginT = System.nanoTime();
        mergeSort(start, end);
        long endT = System.nanoTime();

        super.setExec_time((endT - beginT) / (long)1e9);
        return this.tab;
    }

    public void mergeSort(int start, int end) {
        if ((end - start) > 0) {
            //diviser le tab en 2
            mergeSort(start, start + (end - start) / 2);
            mergeSort(start + (end - start) / 2 + 1, end);
            merge(start, start + (end - start) / 2, start + (end - start) / 2 + 1, end);
        }
    }

    //pr fusioner 2 parties du tab
    public void merge(int start1, int end1, int start2, int end2) {
        int[] tab1 = new int[end1 - start1 + 1];
        int[] tab2 = new int[end2 - start2 + 1];
        int[] tmp = new int[tab1.length + tab2.length];

        System.arraycopy(tab, start1, tab1, 0, tab1.length);
        System.arraycopy(tab, start2, tab2, 0, tab2.length);

        int indexTab1 = 0;
        int indexTab2 = 0;
        int indexTabTmp = 0;

        while (indexTab1 < tab1.length && indexTab2 < tab2.length) {
            if (tab1[indexTab1] < tab2[indexTab2]) {
                tmp[indexTabTmp] = tab1[indexTab1];
                indexTabTmp++;
                indexTab1++;

                super.setIndex1(indexTab1 + start1);
                super.setNb_comparaison(super.getNb_comparaison() + 1);
            } else {
                tmp[indexTabTmp] = tab2[indexTab2];
                indexTabTmp++;
                indexTab2++;

                super.setIndex2(indexTab2 + start2);
                super.setNb_comparaison(super.getNb_comparaison() + 1);
            }
        }

        while (indexTab1 < tab1.length) {
            tmp[indexTabTmp] = tab1[indexTab1];
            indexTab1++;
            indexTabTmp++;

            super.setIndex1(indexTab1 + start1);
            super.setNb_comparaison(super.getNb_comparaison() + 1);
        }

        while (indexTab2 < tab2.length) {
            tmp[indexTabTmp] = tab2[indexTab2];
            indexTab2++;
            indexTabTmp++;

            super.setIndex2(indexTab2 + start1);
            super.setNb_comparaison(super.getNb_comparaison() + 1);
        }

        for (int i = 0; i < tmp.length; i++) {
            tab[start1 + i] = tmp[i];
        }
        super.setTab(tab);
    }

}

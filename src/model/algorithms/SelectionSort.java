package model.algorithms;
public class SelectionSort extends Algorithm {

    public String getName() {
        return super.getName();
    }

    public int getNb_comparaison() {
        return super.getNb_comparaison();
    }

    public SelectionSort() {
        super("SelectionSort");
    }

    @Override
    public int[] sort(int tab[]) {
        super.setNb_comparaison(0);
        long begin = System.nanoTime();
        int[] res = new int[tab.length];
        for (int i = 0; i < res.length; i++) {
            res[i]=tab[i];
        }
        super.setTab(res);
        int size = tab.length;
        for (int i = 0; i < size - 1; i++) {
            int min_idx = i;
            for (int j = i + 1; j < size; j++){
                super.setNb_comparaison(super.getNb_comparaison()+1);
                if (res[j] < res[min_idx]){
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
        long end= System.nanoTime();
        super.setExec_time((end-begin)/1e9);
        return res;
    }

    public double getExec_time() {
        return super.getExec_time();
    }

    // public static void main(String[] args) {
    //     Random random = new Random();

    //     int[] tab = new int[10];

    //     System.out.print("[ ");
    //     for (int i = 0; i < tab.length; i++) {
    //         tab[i] = random.nextInt(100);
    //         System.out.print(tab[i] + " , ");
    //     }
    //     System.out.println(" ]");

    //     System.out.println("after sorting \n");
    //     System.out.print("[ ");
    //     SelectionSort algo = new SelectionSort();
    //     tab = algo.sort(tab);
    //     for (int i = 0; i < tab.length; i++) {
    //         System.out.print(tab[i] + " , ");
    //     }
    //     System.out.println(" ]");

    // }

}
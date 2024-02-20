package model.generators;
import java.util.Random;

public class Random_Generator {
    private int size;
    private double disorder_percentage;
    private int[] tab;

    public Random_Generator(int size, double disorder_percentage) {

        if (disorder_percentage > 100 || disorder_percentage < 0) {
            throw new IllegalArgumentException("Disorder percentage must be between 0% and 100%");
        }

        this.disorder_percentage = disorder_percentage;
        this.size = size;
        this.tab = new int[size];
        for (int i = 0; i < tab.length; i++) {
            this.tab[i] = i;
        }
    }

    public int[] swap_random() {
        int[] res = new int[tab.length];
        for (int i = 0; i < res.length; i++) {
            res[i] = tab[i];
        }

        // (n*n-1)/2 represente le nombre de paires a 100%
        double nb_swaps = ((size * (size - 1)) / 2) * (disorder_percentage / 100);
        System.out.println(nb_swaps);
        Random rand = new Random();
        int idx1;
        int idx2;
        int tmp;
        for (int i = 0; i < nb_swaps; i++) {
            do {
                idx1 = rand.nextInt(size);
                idx2 = rand.nextInt(size);
            } while (idx1 == idx2);

            tmp = res[idx1];
            res[idx1] = res[idx2];
            res[idx2] = tmp;
        }
        return res;
    }
}

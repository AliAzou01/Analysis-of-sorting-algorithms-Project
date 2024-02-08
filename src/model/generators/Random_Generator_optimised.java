package generators;
import java.util.Random;

public class Random_Generator_optimised {
    private int size;
    private double disorder_percentage;
    private int[] tab;

    private double real_percentage;
    private int nb_differences;

    public Random_Generator_optimised(int size, double disorder_percentage) {
        if (disorder_percentage > 100 || disorder_percentage < 0) {
            throw new IllegalArgumentException("Disorder percentage must be between 0% and 100%");
        }

        this.disorder_percentage = disorder_percentage;
        this.size = size;
        this.tab = new int[size];
        for (int i = 0; i < tab.length; i++) {
            this.tab[i] = i;
        }

        nb_differences = 0;
    }

    public synchronized int[] swap_random() {
        int[] res = new int[size];
        for (int i = 0; i < res.length; i++) {
            res[i] = tab[i];
        }

        do {
            int halfSize = size / 2; 
            //ce thread travaille sur la premiére moitier
            Thread thread1 = new Thread(() -> {
                Random rand = new Random();
                int idx1, idx2, tmp;
                int firstIndex = 0;
                int lastIndex = firstIndex + halfSize;
                do {
                    idx1 = firstIndex + rand.nextInt((lastIndex - firstIndex));
                    idx2 = firstIndex + rand.nextInt((lastIndex - firstIndex));
                } while (idx1 == idx2 || (res[idx1] == idx2 || res[idx2] == idx1));

                tmp = res[idx1];
                res[idx1] = res[idx2];
                res[idx2] = tmp;
            });

            // ce thread travaille sur la second moitier 
            Thread thread2 = new Thread(() -> {
                Random rand = new Random();
                int idx1, idx2, tmp;
                int firstIndex = halfSize;
                int lastIndex = size;
                do {
                    idx1 = firstIndex + rand.nextInt((lastIndex - firstIndex));
                    idx2 = firstIndex + rand.nextInt((lastIndex - firstIndex));
                } while (idx1 == idx2 || (res[idx1] == idx2 || res[idx2] == idx1));

                tmp = res[idx1];
                res[idx1] = res[idx2];
                res[idx2] = tmp;
            });

            thread1.start();
            thread2.start();
            //On   attend que les deux threads se terminent pour passé a autre chose 
            try {
                thread1.join();
                thread2.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        } while (!isAcceptablePercentage(calculateDisorder(res)));

        return res;
    }

    public double calculateDisorder(int[] disorderedTable) {
        nb_differences = 0;
        for (int i = 0; i < size; i++) {
            if (this.tab[i] != disorderedTable[i]) {
                nb_differences++;
            }
        }
        double percentage = (double) (nb_differences * 100) / (double) this.tab.length;
        real_percentage = percentage;
        return percentage;
    }

    public boolean isAcceptablePercentage(double percentage) {
        if (size > 30) {
            return this.disorder_percentage - 4 <= percentage && percentage <= this.disorder_percentage + 4;
        } else {
            return this.disorder_percentage - 6 <= percentage && percentage <= this.disorder_percentage + 6;
        }
    }

    public static void main(String[] args) {
        Random_Generator_optimised gen = new Random_Generator_optimised(10000, 90);
        
        int[] tab = gen.swap_random();
        //System.out.println(tab);
    }
}

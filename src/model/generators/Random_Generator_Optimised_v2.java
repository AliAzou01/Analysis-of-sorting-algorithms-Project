package model.generators;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

public class Random_Generator_Optimised_v2 {
    private int size;
    private double disorder_percentage;
    private int[] tab;
    private double real_percentage;
    private int nb_differences;

    public Random_Generator_Optimised_v2(int size, double disorder_percentage) {
        if (disorder_percentage > 100 || disorder_percentage < 0) {
            throw new IllegalArgumentException("Disorder percentage must be between 0% and 100%");
        }

        this.disorder_percentage = disorder_percentage;
        this.size = size;
        this.tab = new int[size];
        for (int i = 0; i < tab.length; i++) {
            this.tab[i] = i;
        }

        nb_differences=0;
    }

    public int getSize() {
        return size;
    }

    public double getDisorder_percentage() {
        return disorder_percentage;
    }

    public synchronized int[] swap_random() {
        int[] res = new int[size];
        for (int i = 0; i < res.length; i++) {
            res[i] = tab[i];
        }
        do{
        int numThreads = Runtime.getRuntime().availableProcessors(); // Get the number of available processors
        Thread[] threads = new Thread[numThreads];
        int sectionSize = size / numThreads;

        for (int i = 0; i < numThreads; i++) {
            final int threadIndex = i;
            threads[i] = new Thread(() -> {
                Random rand = new Random();
                int idx1, idx2, tmp;
                int startIndex = threadIndex * sectionSize;
                int endIndex = (threadIndex == numThreads - 1) ? size : (startIndex + sectionSize);
                do {
                    idx1 = startIndex + rand.nextInt((endIndex - startIndex));
                    idx2 = startIndex + rand.nextInt((endIndex - startIndex));
                } while ((res[idx1]==idx2 || res[idx2]==idx1));

                tmp = res[idx1];
                res[idx1] = res[idx2];
                res[idx2] = tmp;
            });
            threads[i].start();
        }

        // Wait for all threads to finish
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        //System.out.println("nb diff:" +nb_differences);
    }while(!isAcceptablePercentage(calculateDisorder(res)));
        return res;
    }

    public double calculateDisorder(int[] disorderedTable) {
        if (this.tab.length != disorderedTable.length) {
            throw new IllegalArgumentException("the length of disorderedTable must be " + this.tab.length + "/n");
        }
        double percentage = 0.0;
      

        int numThreads = 2; 
        Thread[] threads = new Thread[numThreads];
        int sectionSize = size / numThreads;


        for (int i = 0; i < numThreads; i++) {
            final int threadIndex = i;
            threads[i] = new Thread(() -> {
                int startIndex = threadIndex * sectionSize;
                int endIndex = (threadIndex == numThreads - 1) ? size : (startIndex + sectionSize);

                
                for (int j = startIndex; j < endIndex; j++) {
                    if (this.tab[j] != disorderedTable[j]) {
                        nb_differences++; 
                    }
                }
            });
            threads[i].start();
        }

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // Calcul du pourcentage
        percentage = (double) (nb_differences* 100) / (double) this.tab.length;
        real_percentage = percentage;

        return percentage;
    }

    public boolean isAcceptablePercentage(double percentage) {
        if (size > 30) {
            if (this.disorder_percentage - 3 <= percentage && percentage <= this.disorder_percentage + 3) {
                return true;
            } else {
                return false;
            }
        } else {
            if (this.disorder_percentage - 5 <= percentage && percentage <= this.disorder_percentage + 5) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Random_Generator_Optimised_v2 gen = new Random_Generator_Optimised_v2(10000000, 50);
        long begin = System.currentTimeMillis();
        int[] tab = gen.swap_random();
        long end = System.currentTimeMillis();

        System.out.println("générateur fini en "+(end-begin)/1000+"s");
    }
}
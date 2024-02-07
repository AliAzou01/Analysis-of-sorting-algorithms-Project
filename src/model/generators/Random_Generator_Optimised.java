package generators;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class Random_Generator_Optimised {
    private int size;
    private double disorder_percentage;
    private int[] tab;
    private ArrayList<Integer> visited;
    private double real_percentage;

    public Random_Generator_Optimised(int size, double disorder_percentage) {

        if (disorder_percentage > 100 || disorder_percentage < 0) {
            throw new IllegalArgumentException("Disorder percentage must be between 0% and 100%");
        }

        this.disorder_percentage = disorder_percentage;
        this.size = size;
        this.tab = new int[size];
        for (int i = 0; i < tab.length; i++) {
            this.tab[i] = i;
        }
        visited = new ArrayList<>();

        
    }

    public int getSize() {
        return size;
    }

    public double getDisorder_percentage() {
        return disorder_percentage;
    }


    


    public int[] swap_random() {
        int[] res = new int[size];
        visited.clear();
        // (n*n-1)/2 represente le nombre de paires a 100%
        // double nb_swaps= ((size*(size-1))/2)*(disorder_percentage/100);
        double nb_swaps = (double) ((disorder_percentage * size) / (100 * 2));
        
        
        for (int i = 0; i < res.length; i++) {
            res[i] = tab[i];
        }

        Random rand = new Random();
        int idx1, idx2, tmp;
        for (int i = 0; i < nb_swaps; i++) {
            
            
            do {
                idx1 = rand.nextInt(size);
                idx2 = rand.nextInt(size);
            } while (idx1 == idx2 || visited.contains(idx1) || visited.contains(idx2));
            
            // System.out.println("idx1= "+idx1+" idx2= "+idx2);
            visited.add(idx1);
            visited.add(idx2);
            
            
            tmp = res[idx1];
            res[idx1] = res[idx2];
            res[idx2] = tmp;
            
        }
        
        
    if(isAcceptablePercentage(calculateDisorder(res))){
        swap_random();
    }
        
        return res;
    }

    public int[] getTab() {
        return tab;
    }



    public double calculateDisorder(int[] disordredTable) {
        if (this.tab.length != disordredTable.length) {
            throw new IllegalArgumentException("the length of disordredTable must be " + this.tab.length + "/n");
        }
        double percentage = 0.0;
        int nb_differences = 0;
        for (int i = 0; i < this.tab.length; i++) {
            if (this.tab[i] != disordredTable[i]) {
                nb_differences++;
            }
        }
        // System.out.println("nb de diff= "+nb_differences);
        percentage = (double) (nb_differences * 100) / (double) this.tab.length;
        real_percentage=percentage;
        return percentage;

    }

    public void setDisorder_percentage(double disorder_percentage) {
        this.disorder_percentage = disorder_percentage;
    }

    public double getReal_percentage() {
        return real_percentage;
    }

    public void setReal_percentage(double real_percentage) {
        this.real_percentage = real_percentage;
    }

    public boolean isAcceptablePercentage(double percentage) {
        if(size>30){
            if (this.disorder_percentage -3<= percentage  && percentage  <= this.disorder_percentage+3) {
                return true;
            }else{
                return false;
            }

        }else{
            if (this.disorder_percentage -5<= percentage && percentage <= this.disorder_percentage +5) {
                return true;
            }
        }
        return false;
    }



}
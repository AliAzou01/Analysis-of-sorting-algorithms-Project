package model.generators;

import java.util.Random;

public class MisplacedValueGenerator extends Generator implements ArrayGenerator {


    public MisplacedValueGenerator(int size) {
         super(size);
    }

    @Override
    public int[] generate() {
        tab = new int[size];
        Random rand= new Random();
        System.out.println(size+"=============");
        int idx= rand.nextInt(size);
        for (int i = 0; i < tab.length; i++) {
            tab[i]=i; 
        }
        tab[idx]=rand.nextInt(size)+size;
        return tab;
    }

    




    
}


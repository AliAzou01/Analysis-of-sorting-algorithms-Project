package model.generators;

import java.util.Arrays;

public class ReversedGenerator extends Generator implements ArrayGenerator {

    public ReversedGenerator(int size) {
        super(size);
    }

    @Override
    public int[] generate() {
        tab = new int[size];
        for (int i = 0; i < size; i++) {
            tab[i] = size - i;
        }
        return tab;
    }



}

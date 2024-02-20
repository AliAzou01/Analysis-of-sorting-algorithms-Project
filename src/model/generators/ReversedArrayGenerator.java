package model.generators;

import java.util.Arrays;

public class ReversedArrayGenerator extends Generator implements ArrayGenerator {

    public ReversedArrayGenerator(int size) {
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

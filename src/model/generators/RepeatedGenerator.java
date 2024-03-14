package model.generators;

import java.util.Arrays;

public class RepeatedGenerator extends Generator implements ArrayGenerator {

    public RepeatedGenerator(int size) {
        super(size);
    }

    @Override
    public int[] generate() {
        tab = new int[size];
        for (int i = 0; i < size; i++) {
            tab[i] = i % 5; // 5 fixed values repeated
        }
        return tab;
    }


}

package model.generators;

import java.util.Arrays;

public class RepeatedArrayGenerator implements ArrayGenerator {
    private int size;

    public RepeatedArrayGenerator(int size) {
        this.size = size;
    }

    @Override
    public int[] generate() {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = i % 5; // 5 fixed values repeated
        }
        return array;
    }


}

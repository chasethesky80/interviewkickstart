package com.introtoarrays;

import java.util.Arrays;

public class SortAnArrayIntoAWaveArray {

    public static void main(String[] args) {
        System.out.println("SORT INTO WAVE ARRAY "+ Arrays.toString(waveArray(new int[]{ 10, 90, 49, 2, 1, 5, 23 })));
    }

    private static int[] waveArray(int[] input) {
        for (int i = 1; i < input.length; i=i+2) {
            if (input[i-1] < input[i]) {
                swap(input, i);
            }
            if (input[i] > input[i+1]) {
                swap(input, i);
            }
        }
        return input;
    }

    private static void swap(int[] input, int i) {
        int temp = input[i -1];
        input[i -1] = input[i];
        input[i] = temp;
    }
}

package com.bank.hackerrankproblem;

import java.util.Arrays;

public class CountingSortExample {

    public static int[] countsort(int[] arr) {
        int n = arr.length;
        int maxval = 0;//4, 2, 2, 8, 3, 3, 1, 4
        for (int v : arr) {
            if (v > maxval) {
                maxval = v;//8
            }
        }

        int[] count = new int[maxval + 1];
        for (int v : arr) {
            count[v]++;
        }

        for (int i = 1; i <= maxval; i++) {
            count[i] += count[i - 1];
        }

        int[] output = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            int v = arr[i];
            output[count[v] - 1] = v;
            count[v]--;
        }

        return output;
    }

    public static void main(String[] args) {
        int[] arr = {4, 2, 2, 8, 3, 3, 1, 4};
        System.out.println("Input:  " + Arrays.toString(arr));
        int[] sorted = countsort(arr);
        System.out.println("Sorted: " + Arrays.toString(sorted));
    }
}

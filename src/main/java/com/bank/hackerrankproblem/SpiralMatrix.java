package com.bank.hackerrankproblem;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public class SpiralMatrix {
//    public List<Integer> spiralOrder(int[][] matrix) {
//        List<Integer> res = new ArrayList<>();
//        if(matrix.length == 0 || matrix == null) return res;
//        int top = 0;
//        int bottom = matrix.length - 1;
//        int left = 0;
//        int right = matrix[0].length -1;
//        
//    }
     public static String multiplyStrings(String num1, String num2) {
        // Edge case: if any number is zero
        if (num1.equals("0") || num2.equals("0")) return "0";

        int len1 = num1.length();
        int len2 = num2.length();
        int[] result = new int[len1 + len2];

        // Multiply from right to left (as in manual multiplication)
        for (int i = len1 - 1; i >= 0; i--) {
            int digit1 = num1.charAt(i) - '0';
            for (int j = len2 - 1; j >= 0; j--) {
                int digit2 = num2.charAt(j) - '0';

                int mul = digit1 * digit2;
                int sum = mul + result[i + j + 1]; // Add to current position

                result[i + j + 1] = sum % 10;           // Set unit digit
                result[i + j] += sum / 10;              // Carry to next left
            }
        }

        // Convert result array to string, skipping leading zeros
        StringBuilder sb = new StringBuilder();
        for (int val : result) {
            if (sb.length() != 0 || val != 0) {
                sb.append(val);
            }
        }

        return sb.toString();
    }
}



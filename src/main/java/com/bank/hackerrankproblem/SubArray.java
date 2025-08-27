package com.bank.hackerrankproblem;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class SubArray {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        int[] a = new int [n];
        String x = sc.nextLine();
        String[] parts = x.trim().split("\\s+");
        for(int i = 0; i <n; i++){
            a[i] = Integer.parseInt(parts[i]);
        }
        
        List<List<Integer>> arr = new ArrayList<>();
        int result = 0;
        
        for(int start = 0; start < n; start++){
            for(int end = start; end < n; end++){
                List<Integer> subarr = new ArrayList<>();
                for(int sub = start; sub<= end; sub++){
                    subarr.add(a[sub]);         
                }
                
                int sumOfSubarr = 0;
                    for (Integer integer : subarr) {
                        sumOfSubarr += integer;
                    }
                    if(sumOfSubarr < 0){
                        result++;
                        System.out.println("SubArrays: " + subarr);
                    }
                arr.add(subarr);
            }
            
        }
        System.out.println(result);
    }
}


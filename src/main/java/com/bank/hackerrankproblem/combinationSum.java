package com.bank.hackerrankproblem;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class combinationSum {

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> list = new ArrayList<>();
        
        return list;
    }
    
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        
//        for (int i = 0; i < nums.length; i++) {
//            for (int j = i; j < nums.length; j++) {
//                List<Integer> sub = new ArrayList<>();
//                for (int k = i; k <= j; k++) {
//                    sub.add(nums[k]);
//                }
//                list.add(sub);
//            }
//        }
        Arrays.sort(nums);
        int l = nums.length;
        for (int mask = 0; mask < (1 << l); mask++) {
            List<Integer> sub = new ArrayList<>();
            for (int i = 0; i < l; i++) {
               if((mask & (1 << i)) != 0){
                   sub.add(nums[i]);
               } 
            }
            list.add(sub);
        }
        
        return list;
    }
}

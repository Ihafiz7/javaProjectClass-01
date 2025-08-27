package com.bank.hackerrankproblem;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class Practice {
    public List<Integer> getRow(int rowIndex) {
        List<List<Integer>>  out = new ArrayList<>();
        out.add(new ArrayList<>(List.of(1)));
        for(int i = 1; i < rowIndex; i++){
            List<Integer> prv = out.get(i -1);
            List<Integer> curr = new ArrayList<>();
            curr.add(1);
            for (int j = 0; j < prv.size() -1; j++) {
                curr.add(prv.get(j) + prv.get(j+1));
            }
            curr.add(1);
            out.add(curr);
        }
        return out.get(rowIndex);
        
    }
    
    public int maxProfit(int[] prices) {
        int[] cln = prices.clone();
        Arrays.sort(cln);
        int buy = cln[0];
        int sell = Integer.MIN_VALUE;
        int n =IntStream.range(0, prices.length)
         .filter(i -> prices[i] == buy)
         .findFirst()
         .orElse(0);
        for(int i = n; i <= prices.length;i++){
//            sell = Math.max(sell, i);
            if(prices[i] > sell) sell = prices[i];
        }
        
        int out = prices[sell] - cln[0];
        return out;
    }
}

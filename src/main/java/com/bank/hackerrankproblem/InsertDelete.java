
package com.bank.hackerrankproblem;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InsertDelete {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        int length = sc.nextInt();
        sc.nextLine();
        String str = sc.nextLine();
        String[] s = str.trim().split(" ");
        List<Integer> list = new ArrayList<>();
        for(int i = 0; i< s.length;i++){
            list.add(Integer.parseInt(s[i]));
        }
        
        int numOfOparation = sc.nextInt();
        sc.nextLine();
        for(int i = 0; i < numOfOparation;i++){
            String ops = sc.nextLine();
            String index = sc.nextLine();
            if(ops .equals("Insert")){
                String[] parts = index.trim().split(" ");
                int x = Integer.parseInt(parts[0]);
                int y = Integer.parseInt(parts[1]);
//                if(x >= 0 && x < list.size()){
                    list.add(x, y);
                    System.out.println(list);
//                }
            }
            else if(ops .equals("Delete")){
                int z = Integer.parseInt(index);
                
                if(z >= 0 && z < list.size()){
                    list.remove(z);
                    System.out.println(list);
                }
            }
        }
        for (Integer l : list) {
            System.out.print(l + " ");
        }
    }
}

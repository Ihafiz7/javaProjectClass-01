package com.bank.hackerrankproblem;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MultiList {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numOfLines = sc.nextInt();
        sc.nextLine();

        List<List<Integer>> list = new ArrayList<>();

        for (int i = 0; i < numOfLines; i++) {
            String str = sc.nextLine().trim();
            if (str.isEmpty()) {
                i--;
                continue;
            }

            String[] parts = str.split("\\s+");
            List<Integer> innerList = new ArrayList<>();

            for (String p : parts) {
                innerList.add(Integer.parseInt(p));
            }
            list.add(innerList);
        }
        System.out.println("Lists: " + list);
        int numOfSearch = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < numOfSearch; i++) {
            String str = sc.nextLine().trim();
            String[] parts = str.split("\\s+");
            if (parts.length != 2) {
                System.out.println("ERROR!");
                continue;
            }
            try {
                int x = Integer.parseInt(parts[0]) - 1 ; 
                int y = Integer.parseInt(parts[1]);

                System.out.println(list.get(x).get(y));
            } catch (IndexOutOfBoundsException | NumberFormatException e) {
                System.out.println("ERROR!");
            }
        }

    }
}



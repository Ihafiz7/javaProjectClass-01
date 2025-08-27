
package com.bank.hackerrankproblem;

import java.util.ArrayList;
import java.util.List;

public class Pangram {
    public static String pangrams(String s) {
        int seen = 0;
        for ( char c : s.toLowerCase().toCharArray()) {
            if(c >= 'a' && c <= 'z'){
                seen |= 1 << (c - 'a');
            }
        }
        return (seen == ( 1<< 26) -1) ? "pangram": "not pangram";
        
        
    }
}

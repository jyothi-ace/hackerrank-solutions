// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-bitset/problem?isFullScreen=true
// Problem     Java BitSet
// Difficulty  Easy
// Subdomain   Data Structures
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-29, 12:13 p.m.
// ──────────────────────────────────────────────────

import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        BitSet[] bitSets = { new BitSet(n), new BitSet(n) };
        StringBuilder output = new StringBuilder();

        for (int i = 0; i < m; i++) {
            String op = sc.next();
            int arg1 = sc.nextInt();
            int arg2 = sc.nextInt();

            switch (op) {
                case "AND":
                    bitSets[arg1 - 1].and(bitSets[arg2 - 1]);
                    break;
                case "OR":
                    bitSets[arg1 - 1].or(bitSets[arg2 - 1]);
                    break;
                case "XOR":
                    bitSets[arg1 - 1].xor(bitSets[arg2 - 1]);
                    break;
                case "FLIP":
                    bitSets[arg1 - 1].flip(arg2);
                    break;
                case "SET":
                    bitSets[arg1 - 1].set(arg2);
                    break;
            }

            output.append(bitSets[0].cardinality())
                  .append(' ')
                  .append(bitSets[1].cardinality())
                  .append('\n');
        }

        sc.close();
        System.out.print(output.toString());
    }
}

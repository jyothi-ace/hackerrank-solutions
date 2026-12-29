// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-dequeue/problem?isFullScreen=true
// Problem     Java Dequeue
// Difficulty  Medium
// Subdomain   Data Structures
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-29, 12:00 p.m.
// ──────────────────────────────────────────────────

import java.io.*;
import java.util.*;

public class test {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer("");

        while (!st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        int n = Integer.parseInt(st.nextToken());

        while (!st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        int m = Integer.parseInt(st.nextToken());

        Deque<Integer> deque = new ArrayDeque<Integer>();
        HashMap<Integer, Integer> counts = new HashMap<Integer, Integer>();
        int maxUnique = 0;

        for (int i = 0; i < n; i++) {
            while (!st.hasMoreTokens()) {
                st = new StringTokenizer(br.readLine());
            }
            int num = Integer.parseInt(st.nextToken());

            deque.addLast(num);
            Integer currentCount = counts.get(num);
            if (currentCount == null) {
                counts.put(num, 1);
            } else {
                counts.put(num, currentCount + 1);
            }

            if (deque.size() == m) {
                if (counts.size() > maxUnique) {
                    maxUnique = counts.size();
                }
                if (maxUnique == m) {
                    break;
                }

                int removed = deque.removeFirst();
                int removedCount = counts.get(removed);
                if (removedCount == 1) {
                    counts.remove(removed);
                } else {
                    counts.put(removed, removedCount - 1);
                }
            }
        }

        br.close();
        System.out.println(maxUnique);
    }
}

// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/prime-checker/problem?isFullScreen=true
// Problem     Prime Checker
// Difficulty  Medium
// Subdomain   Advanced
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-29, 12:17 p.m.
// ──────────────────────────────────────────────────


import static java.lang.System.in;

class Prime {
    public void checkPrime(int... numbers) {
        for (int num : numbers) {
            boolean isPrime = num >= 2;
            if (isPrime && num > 2 && num % 2 == 0) {
                isPrime = false;
            } else if (isPrime) {
                for (int i = 3; i <= num / i; i += 2) {
                    if (num % i == 0) {
                        isPrime = false;
                        break;
                    }
                }
            }
            if (isPrime) {
                System.out.print(num + " ");
            }
        }
        System.out.println();
    }
}


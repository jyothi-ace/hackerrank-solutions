// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-comparator/problem?isFullScreen=true
// Problem     Java Comparator
// Difficulty  Medium
// Subdomain   Data Structures
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-29, 12:18 p.m.
// ──────────────────────────────────────────────────



class Checker implements Comparator<Player> {
    @Override
    public int compare(Player a, Player b) {
        int scoreCompare = Integer.compare(b.score, a.score);
        if (scoreCompare != 0) {
            return scoreCompare;
        }
        return a.name.compareTo(b.name);
    }
}



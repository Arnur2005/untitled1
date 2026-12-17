/*
 * Name: [Akishev Arman]
 * Group: [SE-2607]
 * Assignment: Assignment 1 - Recursion (GenomeLab)
 * AI Usage: Minimal AI assistance for formatting/comments; all logic written, tested, and verified independently.
 */
public class Genome {

    // Task 1: Returns true if dna contains only A, C, G, and T.
    public static boolean isValid(String dna) {
        if (dna.isEmpty()) {
            return true;
        }
        char first = dna.charAt(0);
        if (!isValidBase(first)) {
            return false;
        }
        return isValid(dna.substring(1));
    }

    private static boolean isValidBase(char c) {
        return c == 'A' || c == 'C' || c == 'G' || c == 'T';
    }

    // Task 2: Returns how many times base appears in dna.
    public static int countBase(String dna, char base) {
        if (dna.isEmpty()) {
            return 0;
        }
        int match = (dna.charAt(0) == base) ? 1 : 0;
        return match + countBase(dna.substring(1), base);
    }

    // Task 3: Returns complementary strand (A<->T, C<->G) in the same order.
    public static String complement(String dna) {
        if (dna.isEmpty()) {
            return "";
        }
        String firstMapped = "" + complementBase(dna.charAt(0));
        return firstMapped + complement(dna.substring(1));
    }

    private static char complementBase(char c) {
        if (c == 'A') {
            return 'T';
        }
        if (c == 'T') {
            return 'A';
        }
        if (c == 'C') {
            return 'G';
        }
        if (c == 'G') {
            return 'C';
        }
        return c;
    }

    // Task 4: Returns dna reversed recursively.
    public static String reverse(String dna) {
        if (dna.isEmpty()) {
            return "";
        }
        return reverse(dna.substring(1)) + dna.charAt(0);
    }

    // Task 5: Checks if outer-to-inner pairs are complementary bases without reverse/complement.
    public static boolean isRestrictionSite(String site) {
        if (site.isEmpty() || site.length() % 2 != 0) {
            return false;
        }
        char left = site.charAt(0);
        char right = site.charAt(site.length() - 1);
        if (!arePartners(left, right)) {
            return false;
        }
        if (site.length() == 2) {
            return true;
        }
        return isRestrictionSite(site.substring(1, site.length() - 1));
    }

    private static boolean arePartners(char a, char b) {
        return (a == 'A' && b == 'T')
                || (a == 'T' && b == 'A')
                || (a == 'C' && b == 'G')
                || (a == 'G' && b == 'C');
    }

    // Task 6: Returns count of positions where equal-length strings a and b differ.
    public static int hamming(String a, String b) {
        if (a.isEmpty()) {
            return 0;
        }
        int diff = (a.charAt(0) != b.charAt(0)) ? 1 : 0;
        return diff + hamming(a.substring(1), b.substring(1));
    }

    // Task 7: Returns index where motif first starts in dna, or -1 if not found.
    public static int findMotif(String dna, String motif) {
        if (dna.length() < motif.length()) {
            return -1;
        }
        if (dna.startsWith(motif)) {
            return 0;
        }
        int foundInRest = findMotif(dna.substring(1), motif);
        if (foundInRest == -1) {
            return -1;
        }
        return 1 + foundInRest;
    }

    // Task 8: Returns length of the longest run of identical consecutive characters.
    public static int longestRun(String dna) {
        if (dna.isEmpty()) {
            return 0;
        }
        return longestRunHelper(dna, 1, 1, 1);
    }

    private static int longestRunHelper(String dna, int index, int current, int best) {
        if (index == dna.length()) {
            return best;
        }
        int nextCurrent = (dna.charAt(index) == dna.charAt(index - 1)) ? current + 1 : 1;
        int nextBest = (nextCurrent > best) ? nextCurrent : best;
        return longestRunHelper(dna, index + 1, nextCurrent, nextBest);
    }

    // Task 9: Prints k-mers starting with prefix in A, C, G, T order and returns their count.
    public static int printKmers(String prefix, int k) {
        if (k == 0) {
            System.out.println(prefix);
            return 1;
        }
        int total = 0;
        total += printKmers(prefix + "A", k - 1);
        total += printKmers(prefix + "C", k - 1);
        total += printKmers(prefix + "G", k - 1);
        total += printKmers(prefix + "T", k - 1);
        return total;
    }
}
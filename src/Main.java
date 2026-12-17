public class Main {
    public static void main(String[] args) {
        System.out.println(Genome.isValid("GATTACA"));
        System.out.println(Genome.countBase("GATTACA", 'A'));
        System.out.println(Genome.complement("GATTACA"));
        System.out.println(Genome.reverse("GATTACA"));
        System.out.println(Genome.isRestrictionSite("GAATTC"));
        System.out.println(Genome.hamming("GATTACA", "GACTATA"));
        System.out.println(Genome.findMotif("GATTACAGATTACA", "TAC"));
        System.out.println(Genome.longestRun("AAGGGTC"));
        System.out.println(Genome.printKmers("GA", 1));
    }
}
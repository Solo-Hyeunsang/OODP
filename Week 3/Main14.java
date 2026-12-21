package week3;

public class Main14 {
    public static void main(String[] args) {

        Competitor c = new ArcheryCompetitor();

        try {
            EsportsCompetitor e = (EsportsCompetitor) c;

            System.out.println(e.getGamePlayed());

        } catch (ClassCastException e) {
            System.out.println("Error: Cannot convert ArcheryCompetitor to EsportsCompetitor.");
        }

        System.out.println("Program continues normally.");
    }
}
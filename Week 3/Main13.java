package week3;

public class Main13 {
    public static void main(String[] args) {

        Competitor c = new EsportsCompetitor();

        if (c instanceof EsportsCompetitor) {

            EsportsCompetitor e = (EsportsCompetitor) c;

            System.out.println("Game Played: " + e.getGamePlayed());

        } else {
            System.out.println("Object is not an EsportsCompetitor");
        }
    }
}
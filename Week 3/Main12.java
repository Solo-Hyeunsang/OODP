package week3;

import java.util.ArrayList;

public class Main12 {
    public static void main(String[] args) {

        ArrayList<Competitor> competitors = new ArrayList<>();

        competitors.add(new ArcheryCompetitor());
        competitors.add(new EsportsCompetitor());
        competitors.add(new ShootingCompetitor());

        for (Competitor c : competitors) {

            if (c instanceof ArcheryCompetitor) {
                ArcheryCompetitor a = (ArcheryCompetitor) c;
                a.shootArrow();
            }

            else if (c instanceof EsportsCompetitor) {
                EsportsCompetitor e = (EsportsCompetitor) c;
                System.out.println("Game Played: " + e.getGamePlayed());
            }

            else if (c instanceof ShootingCompetitor) {
                ShootingCompetitor s = (ShootingCompetitor) c;
                s.practiceShooting();
            }
        }
    }
}
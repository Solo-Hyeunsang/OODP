package week3;

import java.util.ArrayList;

public class Main10 {
    public static void main(String[] args) {

        Competitor a = new ArcheryCompetitor();
        Competitor e = new EsportsCompetitor();
        Competitor s = new ShootingCompetitor();

        ArrayList<Competitor> competitors = new ArrayList<>();

        competitors.add(a);
        competitors.add(e);
        competitors.add(s);

        for (Competitor c : competitors) {
            System.out.println(c.getFullDetails());
        }
    }
}
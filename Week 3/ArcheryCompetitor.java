package week3;

public class ArcheryCompetitor extends Competitor {

    @Override
    public double getOverallScore() {
        return 9.0;
    }

    @Override
    public String getFullDetails() {
        return "Archery Competitor - Score: " + getOverallScore();
    }

    public void shootArrow() {
        System.out.println("Shooting an arrow");
    }
}
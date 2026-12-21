package week3;

public class ShootingCompetitor extends Competitor {

    @Override
    public double getOverallScore() {
        return 7.0;
    }

    @Override
    public String getFullDetails() {
        return "Shooting Competitor - Score: " + getOverallScore();
    }

    public void practiceShooting() {
        System.out.println("Practicing shooting");
    }
}
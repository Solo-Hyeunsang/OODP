package week3;

public class EsportsCompetitor extends Competitor {

    @Override
    public double getOverallScore() {
        return 8.0;
    }

    @Override
    public String getFullDetails() {
        return "Esports Competitor - Score: " + getOverallScore();
    }

    public String getGamePlayed() {
        return "Valorant";
    }
}
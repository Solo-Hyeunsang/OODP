package week3;

public class AdvancedCompetitor extends XXXCompetitor {

    public AdvancedCompetitor(String firstName, String lastName) {
        super(103, firstName, lastName);
    }

    @Override
    public double getOverallScore() {
        return 9.0;
    }

    public void extraTraining() {
        System.out.println("Advanced competitor is doing extra training.");
    }
}
package week3;

public class Main11 {
    public static void main(String[] args) {

        XXXCompetitor c = new AdvancedCompetitor("krish", "Singh");

        System.out.println("Overall Score: " + c.getOverallScore());

        ((AdvancedCompetitor) c).extraTraining();
    }
}
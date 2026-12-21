package week3;

public class Main4 {
    public static void main(String[] args) {

        BeginnerCompetitor b = new BeginnerCompetitor("Krish", "Singh");

        IntermediateCompetitor i = new IntermediateCompetitor("Sita", "Danuwar");

        AdvancedCompetitor a = new AdvancedCompetitor("Krisha", "Thapa");

        System.out.println("Beginner Score: " + b.getOverallScore());
        System.out.println("Intermediate Score: " + i.getOverallScore());
        System.out.println("Advanced Score: " + a.getOverallScore());
    }
}

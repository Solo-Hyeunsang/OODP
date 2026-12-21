package week3;

public class Main {
    public static void main(String[] args) {

        XXXCompetitor x = new XXXCompetitor(1, "Krish", "Singh");

        x.setLevel("Beginner");
        x.setCountry("Nepal");

        System.out.println("Name: " + x.getName().getFirstName() + " " + x.getName().getLastName());
        System.out.println("Competitor ID: " + x.getCompetitorID());
        System.out.println("Level: " + x.getLevel());
        System.out.println("Country: " + x.getCountry());
        System.out.println("Overall Score: " + x.getOverallScore());
    }
}

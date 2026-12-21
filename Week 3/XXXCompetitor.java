package week3;

public class XXXCompetitor {
    private final int competitorID;
    private Name name;
    private String level;
    private String country;

    public XXXCompetitor(int competitorID, String firstName, String lastName) {
        this.competitorID = competitorID;
        this.name = new Name(firstName, lastName);
    }

    public int getCompetitorID() {
        return competitorID;
    }

    public Name getName() {
        return name;
    }

    public void setName(Name name) {
        this.name = name;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getOverallScore() {
        return 9.0;
    }
}
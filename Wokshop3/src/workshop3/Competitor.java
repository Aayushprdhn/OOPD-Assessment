package workshop3;

public class Competitor {
    private String name;
    private String country;
    private double score;

    public Competitor(String name, String country, double score) {
        this.name = name;
        this.country = country;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public double getScore() {
        return score;
    }

    public double getOverallScore() {
        return score;
    }

    public String getFullDetails() {
        return name + " | " + country + " | " + getOverallScore();
    }
}
package workshop3;

public class AayushCompetitor {
    private final int competitorID;
    private Name name;
    private String level;
    private String country;

    public AayushCompetitor(int competitorID, Name name, String level, String country) {
        if (competitorID < 0) {
            throw new IllegalArgumentException("Negative ID");
        }
        this.competitorID = competitorID;
        this.name = name;
        setLevel(level);
        this.country = country;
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
        if ("Beginner".equals(level) || "Intermediate".equals(level) || "Advanced".equals(level)) {
            this.level = level;
        } else {
            throw new IllegalArgumentException("Invalid level");
        }
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getOverallScore() {
        return 0.0;
    }

    public double getOverallScore(double[] scores) {
        if (scores == null || scores.length == 0) {
            return 0.0;
        }
        double sum = 0.0;
        for (double s : scores) {
            sum += s;
        }
        return sum / scores.length;
    }

    public double getOverallScore(double[] scores, boolean useLevelWeight) {
        if (scores == null || scores.length == 0) {
            return 0.0;
        }
        double avg = getOverallScore(scores);
        if (!useLevelWeight) {
            return avg;
        }

        double weight;
        switch (level) {
            case "Beginner":
                weight = 1.0;
                break;
            case "Intermediate":
                weight = 1.25;
                break;
            case "Advanced":
                weight = 1.5;
                break;
            default:
                weight = 1.0;
        }
        return avg * weight;
    }
}
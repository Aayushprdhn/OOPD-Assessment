package workshop3;

public class BeginnerCompetitor extends AayushCompetitor {
    private double[] scores;

    public BeginnerCompetitor(int competitorID, Name name, String country, double[] scores) {
        super(competitorID, name, "Beginner", country);
        this.scores = scores;
    }

    @Override
    public double getOverallScore() {
        if (scores == null || scores.length == 0) {
            return 0.0;
        }
        double sum = 0.0;
        for (double s : scores) {
            sum += s;
        }
        return (sum / scores.length) * 0.9;
    }
}
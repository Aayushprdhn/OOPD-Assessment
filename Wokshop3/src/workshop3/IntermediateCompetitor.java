package workshop3;

public class IntermediateCompetitor extends AayushCompetitor {
    private double[] scores;

    public IntermediateCompetitor(int competitorID, Name name, String country, double[] scores) {
        super(competitorID, name, "Intermediate", country);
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
        return (sum / scores.length) * 1.1;
    }
}
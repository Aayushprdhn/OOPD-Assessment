package workshop3;

public class ShootingCompetitor extends Competitor {
    private double accuracyPercentage;

    public ShootingCompetitor(String name, String country, double score, double accuracyPercentage) {
        super(name, country, score);
        this.accuracyPercentage = accuracyPercentage;
    }

    public double getAccuracyPercentage() {
        return accuracyPercentage;
    }

    public void checkSightAlignment() {
        System.out.println("Sight aligned");
    }

    @Override
    public double getOverallScore() {
        return getScore() + (accuracyPercentage * 0.2);
    }

    @Override
    public String getFullDetails() {
        return super.getFullDetails() + " | Shooting | " + accuracyPercentage + "%";
    }
}
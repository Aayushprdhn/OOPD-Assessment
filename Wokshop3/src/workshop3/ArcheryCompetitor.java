package workshop3;

public class ArcheryCompetitor extends Competitor {
    private int bullseyes;

    public ArcheryCompetitor(String name, String country, double score, int bullseyes) {
        super(name, country, score);
        this.bullseyes = bullseyes;
    }

    public int getBullseyes() {
        return bullseyes;
    }

    public void shootArrow() {
        System.out.println("Arrow shot");
    }

    @Override
    public double getOverallScore() {
        return getScore() + (bullseyes * 2.5);
    }

    @Override
    public String getFullDetails() {
        return super.getFullDetails() + " | Archery | Bullseyes: " + bullseyes;
    }
}
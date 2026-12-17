package workshop3;

public class EsportsCompetitor extends Competitor {
    private String gamePlayed;

    public EsportsCompetitor(String name, String country, double score, String gamePlayed) {
        super(name, country, score);
        this.gamePlayed = gamePlayed;
    }

    public String getGamePlayed() {
        return gamePlayed;
    }

    @Override
    public double getOverallScore() {
        return getScore() * 1.05;
    }

    @Override
    public String getFullDetails() {
        return super.getFullDetails() + " | Esports | " + gamePlayed;
    }
}
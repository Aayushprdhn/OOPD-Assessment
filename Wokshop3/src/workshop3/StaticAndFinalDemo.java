package workshop3;

public class StaticAndFinalDemo {
    public void run() {
        CompetitionRules rules = new CompetitionRules();
        rules.displayRules();

        AayushCompetitor c = new AdvancedCompetitor(4, new Name("Suman", "Karki"), "Nepal", new double[]{85.0, 90.0});
        System.out.println(c.getCompetitorID());
    }
}
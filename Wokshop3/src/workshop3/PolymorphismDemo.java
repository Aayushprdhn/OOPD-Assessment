package workshop3;

public class PolymorphismDemo {
    public void run() {
        AayushCompetitor b = new BeginnerCompetitor(1, new Name("Aarav", "Sharma"), "Nepal", new double[]{70.0, 80.0});
        AayushCompetitor im = new IntermediateCompetitor(2, new Name("Riya", "Thapa"), "Nepal", new double[]{80.0, 85.0});
        AayushCompetitor c = new AdvancedCompetitor(3, new Name("Kiran", "Gurung"), "Nepal", new double[]{88.0, 92.0});

        System.out.println(b.getOverallScore());
        System.out.println(im.getOverallScore());
        System.out.println(c.getOverallScore());

        double[] scores = {75.0, 85.0, 90.0};
        System.out.println(c.getOverallScore(scores));
        System.out.println(c.getOverallScore(scores, true));

        try {
            c.setLevel("Invalid");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
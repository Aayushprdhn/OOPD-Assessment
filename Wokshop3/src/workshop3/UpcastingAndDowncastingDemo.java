package workshop3;

import java.util.ArrayList;

public class UpcastingAndDowncastingDemo {
    public void run() {
        AayushCompetitor c = new AdvancedCompetitor(5, new Name("Nabin", "Rai"), "Nepal", new double[]{90.0, 95.0});
        System.out.println(c.getOverallScore());
        if (c instanceof AdvancedCompetitor) {
            ((AdvancedCompetitor) c).extraTraining();
        }

        Competitor archerRef = new ArcheryCompetitor("Sujan", "Nepal", 82.0, 6);
        System.out.println(archerRef.getOverallScore());

        Competitor c1 = new ArcheryCompetitor("Sujan", "Nepal", 82.0, 6);
        Competitor c2 = new EsportsCompetitor("Nisha", "Nepal", 88.0, "Valorant");
        Competitor c3 = new ShootingCompetitor("Prakash", "Nepal", 85.0, 94.5);

        ArrayList<Competitor> list = new ArrayList<>();
        list.add(c1);
        list.add(c2);
        list.add(c3);

        for (Competitor comp : list) {
            System.out.println(comp.getFullDetails());
        }

        for (Competitor comp : list) {
            if (comp instanceof ArcheryCompetitor) {
                ((ArcheryCompetitor) comp).shootArrow();
            } else if (comp instanceof EsportsCompetitor) {
                System.out.println(((EsportsCompetitor) comp).getGamePlayed());
            } else if (comp instanceof ShootingCompetitor) {
                ((ShootingCompetitor) comp).checkSightAlignment();
            }
        }

        Competitor esportsUpcast = new EsportsCompetitor("Rohan", "Nepal", 90.0, "CS2");
        if (esportsUpcast instanceof EsportsCompetitor) {
            EsportsCompetitor ec = (EsportsCompetitor) esportsUpcast;
            System.out.println(ec.getGamePlayed());
        }
    }
}
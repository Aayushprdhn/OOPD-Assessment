package workshop3;

public class Main {
	public static void main(String[] args) {
		
		Name n = new Name("Aayush", "Pradhan");
		System.out.println(n);
		
		AayushCompetitor c = new AayushCompetitor(1,n,"abc", "Nepal");
		System.out.println(c.getCompetitorID());
		c.getName();
		c.getLevel();
		c.getCountry();
	}
}

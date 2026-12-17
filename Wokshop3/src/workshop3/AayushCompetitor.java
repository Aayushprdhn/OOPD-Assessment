package workshop3;

public class AayushCompetitor {
	private int competitorID;
	private Name name;
	private String level;
	private String country;
	
	AayushCompetitor(int competitorID, Name name, String level, String country){
		this.competitorID = competitorID;
		this.setName(name);
		setLevel(level);
		this.country = country;
	}
	
	//Getter and Setter for CompetitorID
	public int getCompetitorID() {
		return competitorID;
	}
	
	public void setCompetitorID(int competitorID) {
		this.competitorID = competitorID;
	}
	
	// Getter and Setter for name
	
	public Name getName() {
		return name;
	}
	
	public void setName(Name name) {
		this.name = name;
	}
	
	//Getter and Setter for level
	
	public String getLevel() {
		return level;
	}
	
	public void setLevel(String level) {
		if(level.equals("Beginner") || level.equals("Intermidiate") || level.equals("Advanced")) {
			this.level = level;
		}else {
			System.out.println("False level");
		}
	}
	
	//GEtter and Setter for country
	
	public String getCountry() {
		return country;
	}
	
	public void setCountry(String country) {
		this.country = country;
	}
	
	// method for OverAllScore
	
	public double getOverallScore() {
		return 0.0;
	}
}

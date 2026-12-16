package tutorial3;

public class task3 {
	public static void main(String[] args) {
		Competitor c = new shooter(95.5);
		if (c instanceof shooter) {
			shooter s = (shooter) c;
		}else {
			System.out.print("Downcasting failed");
		}
		System.out.println("Overall Score: "+ c.getOverallScore());
	}
}


class Competitor{
	public double getOverallScore() {
		return 0.0;
	}
}

class shooter extends Competitor{
	
	private double shootingScore;
	
	public shooter(double shootingScore) {
		this.shootingScore = shootingScore;
	}
	@Override
	public double getOverallScore() {
		return shootingScore;
	}
}
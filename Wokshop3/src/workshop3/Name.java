package workshop3;

public class Name{
	private final String Fname;
	private final String Lname;
	
	Name(String Fname, String Lname){
		this.Fname = Fname;
		this.Lname = Lname;
	}
	
	//only getter for FirstName
	public String getFname() {
		return Fname;
	}
	
	//only getter for LastName
	public String getLname() {
		return Lname;
	}
	@Override
	public String toString() {
		return Fname + " " + Lname;
	}
}

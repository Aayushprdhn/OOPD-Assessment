
public class qn11 {
	private String title;
	private String author;
	private int year;
	
	public qn11(String title,String author, int year) {
		this.title = title;
		this.author = author;
		this.year = year;
	}
	
	@Override
	public String toString() {
		return title + author + (year);
	}
	public static void main(String[] args) {
		qn11 book = new qn11("Harry pooter","abc ", 1999);
		System.out.print(book);
	}
}
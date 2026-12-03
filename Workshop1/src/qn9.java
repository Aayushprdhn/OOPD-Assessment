import java.util.Scanner;

public class qn9 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter radius: ");
		int r = sc.nextInt();
		
		double Area = 3.14 * r * r;
		System.out.print("Area of Circle: " + Area);
	}
}

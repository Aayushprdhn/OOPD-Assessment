import java.util.Scanner;
public class qn7 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Principal Amount: ");
		int p = sc.nextInt();
		
		System.out.print("Enter rate: ");
		int r = sc.nextInt();
		
		System.out.print("Enter Time: ");
		int t = sc.nextInt();
		
		double interest = (p*t*r)/100; 
				
		System.out.print("Interest amount is: " + interest);
	}
}

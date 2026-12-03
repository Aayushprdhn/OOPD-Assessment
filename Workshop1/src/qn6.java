import java.util.Scanner;
public class qn6 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter temperature in celcius: ");
		double c = sc.nextDouble();
		
		double F = c * 9/5 + 32;
		System.out.print("Temperature in Fahrenheit: " + F);
	}
}

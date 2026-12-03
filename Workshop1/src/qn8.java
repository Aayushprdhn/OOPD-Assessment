import java.util.Scanner;
public class qn8 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter first number: ");
		int a = sc.nextInt();
		
		System.out.print("Enter second number: ");
		int b = sc.nextInt();
		
		System.out.print("Addition: " + (a+b) + 
						" Substraction" + (a-b) +
						" Multiplication: " + (a*b)+
						" Division: " + (a/b));
	}
}

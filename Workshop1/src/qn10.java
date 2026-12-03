import java.util.Scanner;
public class qn10 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Price: ");
		double price = sc.nextDouble();
		
		System.out.print("Enter the item quantity: ");
		double quantity = sc.nextDouble();
		
		double Total = quantity * price;
		System.out.print("Total: "+Total);
	}
}

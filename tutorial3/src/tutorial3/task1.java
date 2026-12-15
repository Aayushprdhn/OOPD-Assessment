package tutorial3;

public class task1 {
	public static void main(String[] args) {
		BankAccount b = new BankAccount();
		b.setBalance(100);
		b.deposit(20);
		b.withdraw(10);
	}
}

class BankAccount{
	private int accountNumber;
	private int balance;
	
//	Setter
	public void setBalance(int amount) {
		this.balance = amount;
	}
	
	//Getter
	public int getBalance() {
		return balance;
	}
	
	public void deposit(int amount) {
		if (amount > 0) {
			balance += amount;
			System.out.println("Depositied: " + amount);
			System.out.print("Total balance: " + balance);

		}else {
			System.out.print("Invalid");
		}
	}
	
	public void withdraw(int amount) {
		if(amount > 0) {
			balance -= amount;
		}else {
			System.out.print("Invalid amount");
		}
	}
}
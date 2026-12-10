
public class task1 {
	public static void main(String[] args) {
		Car c = new Car();
		c.start();
	}
}

class Vechile{
	void start() {
		System.out.print("Car is working? ");
	}
}

class Car extends Vechile{
	@Override
	void start(){
		System.out.print("Car Started");
	}
}
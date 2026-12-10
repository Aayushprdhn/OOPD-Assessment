
public class task6 {
	public static void main(String[] args) {
		Car2 c = new Car2();
		c.start();
	}
}

class Vechile2{
	void start() {
		System.out.println("Vechile is starting");
	}
}

class Car2 extends Vechile2{
	@Override
	void start() {
		super.start();
		System.out.println("this is gtr");
	}
}
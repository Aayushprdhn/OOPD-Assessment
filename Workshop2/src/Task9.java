
public class Task9 {
	public static void main(String[] args) {
		Car3  c = new Car3();
		
		c.run();
	}
}

interface Runnable{
	void run();
}

class Car3 implements Runnable{
	@Override
	public void run() {
		System.out.print("Car is running");
	}
}


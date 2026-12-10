
public class Task10 {
	public static void main(String[] args) {
		Duck d = new Duck();
		
		d.swim();
		d.fly();
	}
}

interface Swimable{
	void swim();
}

interface Flyable2{
	void fly();
}

class Duck implements Swimable, Flyable2{
	@Override
	public void swim() {
		System.out.print("Duck can swim ");
		
	}
	
	@Override
	public void fly() {
		System.out.print("and fly");
	}
}

public class task4 {
	public static void main(String[] args) {
		Eagle e = new Eagle();
		
		e.eat();
		e.fly();
	}
}

interface Flyable{
	void fly();
}

class Bird implements Flyable{
	@Override
	public void fly() {
		System.out.print("Bird is flying");
	}
}

class Animal2{
	public void eat() {
		System.out.print("Animal is eating");
	}
}

class Eagle extends Animal2 implements Flyable{
	@Override
	public void fly() {
		System.out.print("Eagle is wat");
	}
}

public class task3 {
	public static void main(String[] args) {
		Dog d = new Dog();
		d.sound();
		
		Cat c = new Cat();
		c.sound();
	}
}

class Animal{
	void sound() {
		System.out.print("Animals sound: ");
	}
}

class Dog extends Animal{
	@Override
	void sound() {
		System.out.print(" Barks");
	}
}

class Cat extends Animal{
	@Override
	void sound() {
		System.out.print(" Meow");
	}
}
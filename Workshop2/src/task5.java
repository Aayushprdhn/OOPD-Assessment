
public class task5 {
	public static void main(String[] args) {
		Dog2 d = new Dog2("Buddy ");
	}
}

class Animal3{
	Animal3(String name){
		System.out.print("Animal created: " + name);
	}
}

class Dog2 extends Animal3{
	Dog2(String name){
		super(name);
		System.out.print("Dog created");
	}
}
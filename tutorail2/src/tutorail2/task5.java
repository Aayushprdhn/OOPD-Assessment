package tutorail2;

public class task5 {
	public static void main(String[] args) {
		
	}
}

class Animal{
	String name;
	double weight;
	String color;
	int age;
}

class Dog extends Animal{
	String breed;
	boolean indoor;
	
	Dog(String n, double w, String c, int a, String b, boolean door){
		name = n;
		weight = w;
		color = c;
		breed = b;
		indoor = door;
	}
	
	void display() {
		System.out.print(name + weight + color + age + breed + indoor);
	}
}

class Cat extends Animal{
	int height;
	
	Cat(String n, double w, String c, int a, int h){
		name = n;
		weight = w;
		color = c;
		age = a;
		height = h;
	}
}
package tutorail2;

public class task6 {
	public static void main(String[] args) {
		Rectangle rec = new Rectangle("Red", 2, 3);
		rec.printArea();
	}
}

class Shape{
	String color;
	
	void printArea() {
		System.out.print("Area is");
	}
}

class Rectangle extends Shape{
	int length;
	int width;
	
	Rectangle(String color, int length, int width){
		super.color = color;
		this.length = length;
		this.width = width;
	}
	@Override
	void printArea() {
		System.out.print(color + " rectangle area is: " + (length * width));
	}
}
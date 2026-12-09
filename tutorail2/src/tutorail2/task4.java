package tutorail2;

public class task4 {
	public static void main(String[] args) {
		Child c = new Child();
		c.displayChild();
		c.displayParent();
		c.displayGrant();
	}
}

class GrandParent{
	void displayGrant() {
		System.out.print("I am grandparent ");
	}
}

class Parent extends GrandParent{
	void displayParent() {
		System.out.print("I am a Parent ");
	}
}

class Child extends Parent{
	void displayChild() {
		System.out.print("I am a child ");
	}
}
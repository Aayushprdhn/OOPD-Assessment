package tutorail2;


public class task3{
	public static void main(String[] args) {
		Employee e = new Employee("Aayush",19,12);
		e.display();
	}
}
class Person{
		String name;
		int age;
	
}

class Employee extends Person{
	int employeeId;
	
	Employee(String n, int a, int Id){
		name = n;
		age = a;
		employeeId = Id;
	}
	void display() {
		System.out.print(name + age + employeeId);
	}
}

public class task2 {
	public static void main(String[] args) {
		Manager m = new Manager();
		m.name = "Aayush";
		m.department = "HR";
		m.employeeRole = "Head";
		
		m.displayInfo();
		m.displayRole();
		m.displayDepartment();
	}
}

class Person{
	String name;
	void displayInfo(){
		System.out.print("Name: " + name);
	}
}

class Employee extends Person{
	String employeeRole;
	void displayRole() {
		System.out.print(" Role: "+employeeRole);
	}
}

class Manager extends Employee{
	String department;
	void displayDepartment() {
		System.out.print(" Department: "+department);
	}
}
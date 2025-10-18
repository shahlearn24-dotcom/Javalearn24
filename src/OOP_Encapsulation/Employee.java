package OOP_Encapsulation;

public class Employee {
	
	private String name ;
	private int age ;
	private double salary ;
	private boolean isActive ;
	
	//public /getter setter
	public Employee(String name, int age, double salary, boolean isActive) {
		this.name = name;
		this.age = age;
		this.salary = salary;
		this.isActive = isActive;
	}




	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		if (age>=18) {
			this.age = age;}
		else {
				System.out.println("age cannot be less then 18");
			}
			
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public boolean isActive() {
		return isActive;
	}

	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}

//	public static void main(String[] args) {
//		Employee e1 = new Employee ();
//		
//		
//		
		
	}



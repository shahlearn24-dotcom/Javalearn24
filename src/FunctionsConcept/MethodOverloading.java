package FunctionsConcept;

public class MethodOverloading {
	
	//cannot create a function inside a function .
	// but we can call a function from a function 
	//no concept of nested function 
	//functions are parallel to each other 
	
	public void test() {
		
	}
	public void name() {
		
	}
	public int calculateSalary(int baseSalary ,int bonus ,int tax ,int performanceBonus,boolean isApplicable ) {
		int finalSalary = baseSalary + bonus - tax;
		if (isApplicable) {
		finalSalary = finalSalary + performanceBonus;	
		}
		
		return finalSalary;
	}
	
	

	public static void main(String[] args) {
		MethodOverloading obj = new MethodOverloading ();
		int salary = obj.calculateSalary(100000, 98000, 10000, 50000, true);
		System.out.println(salary);
		salary = obj.calculateSalary(100000, 100000, 1000, 50000, true);
		System.out.println(salary);
		salary = obj.calculateSalary(100000, 100000, 1000, 50000, false);
		System.out.println(salary);
		
		
	}

}

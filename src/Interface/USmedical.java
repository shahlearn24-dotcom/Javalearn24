package Interface; 

public interface USmedical extends WHO {
	

 	// interface methods cannot have any method body --also called as abstract method
	// these are called - method declaration / method prototype 
	// Cannot create the object of the interface 
	//there is no business logic in the interface method 
	// abstract method -no method body - abstraction 
	// interface variable is by default static and final 
	// WE CANNOT ACCESS static method by child class calling from interface to class
	//we cannot override static method (it is called method hiding )
	
	public void physioServices ();
	public void oncology ();
	public void dentalServices ();
	public void emergencyServices ();
	
	int MIN_FEE = 10 ; //interface variable 
	
	//After jdk 1.8 (8) there are two major changes 
	//1.we can have static method with method body :
	//this static method cannot be overridden 
	public static void printbilling () {
		System.out.println("US --- BILLING");
	}
	
	//2.we can have a default method with method body(with business logic) : non static method 
	//default method is only for interface 
	//default method can be overridden 
	default void medicalRecords () {
		System.out.println("US medical records");
	}
}

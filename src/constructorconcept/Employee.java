package constructorconcept;

public class Employee {
	
	String name;
	int age ;
	int salary ;
	String dob ;
	boolean isActive ;
	char gender ;
	
	// NOTE ;
	//constructor of the class 
	// will help me to create the object on the basis of the given requirement 
	// will help to initialize the class variable using "this " keyword 
	//constructor  will be called when we create the object ; depends on the passing values 
	//Constructor will have the same name as the class name
	//Duplicate constructor are not allowed in the class 
	// but we can overload the constructor with different params 
	// constructor will not return anything / there is no return type and no void 
	// constructor is not a function 
	// constructor should not have business logic
	// business logic should be written in the function and function will return something 
	// constructor with "0 param" will also be called - Default constructor **
	// * If no constructor is added then JVM will add a default constructor .
	
	//** function vs Constructor **
	// function can have any name but Constructor will have the same name as class name 
	// function may or may not return ,but Constructor will never return 
	// no business logic in the Constructor ,business logic will be written in function
	// Constructor cannot be static ,function can be static 
	// Function will be called using object reference name or using the class name ,Constructor will be called 
	// when we create the object 
	// Constructor or function can be overloaded 
	// Constructor is preventing to create unneccassary object 
	//Constructor is used to initialize the instance variables using "this" keyword  	
	
	//Acceptance criteria : emp reg form :
	//name , age
	//name , age ,dob 
	// name ,age ,salary 
	// name ,age ,salary ,dob ,is Active ,gender 
	// no info --> no employee reg --> no need to create employee with blank info 
	
	public Employee (String name2, int Age2 ) {
		// this.G = L ;
		this.name = name2 ;
		this.age = Age2 ;
	}

	public Employee(String name, int age, int salary, String dob, boolean isActive, char gender) {
		this.name = name;
		this.age = age;
		this.salary = salary;
		this.dob = dob;
		this.isActive = isActive;
		this.gender = gender;
	}



//	public Employee () {
//		System.out.println("constructor 0 param ");
//	}
//		public Employee (int a ) {
//			System.out.println("constructor 1 param " + a);
//		}
//		public Employee (int a, String b) {
//			System.out.println("constructor 1 param "+a+b);
//		}

		
	public static void main(String[] args) {

//		Employee e1 = new Employee();
//		Employee e2 = new  Employee(100) ;
//		Employee e3 = new Employee(250, "Selenium" );
		
		//CRUD
		
		Employee e1 = new Employee("abhi",30);   // CREATE ( POST )
		System.out.println(e1.name+" "+ e1.age +" "+e1.salary +" "+e1.dob +" "+e1.isActive +" "+e1.gender);// READ ( GET )
		
		e1.salary = 300000 ; // UPDATE  (PUT / PATCH )
		System.out.println(e1.name+" "+ e1.age +" "+e1.salary +" "+e1.dob+" "+e1.isActive +" "+e1.gender);  // READ ( GET )
		
		Employee e2 = new Employee("bala", 27, 400000, "01-01-1996", true, 'M') ;
		System.out.println(e2.name+" "+ e2.age +" "+e2.salary +" "+e2.dob+" "+e2.isActive +" "+e2.gender);
		
	}
}


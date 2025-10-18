package FunctionsConcept;

public class Employee {
	
	//cannot create a function/method inside a function/method
	//create method within the class
	
	//1. create no input & no return
	//name : test
	//if there is function with no returns they are called void functions 
	
	public void test() {
		System.out.println("test method");
	}
	//2.No input but some return :
	// "String getTrainerName()" is the signature 
	public String getTrainerName() {  //parameters we are passing "0" return type is String 
		System.out.println("get trainer name ");
		String name = "Naveen";
		return name;
	}
	public int getMarks() {
		System.out.println("getting final marks");		
		int a= 10;
		int b =20;
		int c = -5;
		int finalMarks =a+b+c ;
		return finalMarks ;
	}
	
	public boolean isElementExist() {
		System.out.println("checking ele exists");
		return true;
	}
	
	//3.some input and some return 
	//2 parameters 
	public int add (int a,int b) { //a and b are the parameters 
		System.out.println("adding two integers");
		int sum = a+b ;
		return sum;
	}
	public static void main(String[] args) { //method and function both are the same thing 
		//create an object of this class :
		Employee e1 = new Employee ();
		e1.test();
		String n = e1.getTrainerName(); //method 1 (prefer this as we can use "n" anywhere ahead )
		System.out.println(n);
		if (n.equals("Naveen")) {
			System.out.println("Lets open NAL");
		}
 		System.out.println(e1.getTrainerName()); //method 2 
		int m = e1.getMarks();
		System.out.println(m);
		
		boolean flag = e1.isElementExist();
		if (flag) {
			System.out.println("click on it..");
		}
		else {
			System.out.println("ele not found ");
		}
	
		
		int s1 = e1.add(10, 20); //10 and 20 are the arguments (call be value)
		System.out.println(s1);
		int s2 = e1.add(-90, -90);
		System.out.println(s2);
		int s3 = e1.add(10, 30);
		System.out.println(s3);
		
		
		
		
		
		
		
		
		
		
		
	}

}

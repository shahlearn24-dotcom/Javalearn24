package ExceptionHandling;

public class Employee {
	
	String name ;

	public static void main(String[] args) {
		System.out.println("A");
		System.out.println("A");
		System.out.println("A");
		
	
		
		try {
			int i = 9/0; 	 //AE
			System.out.println(i);
			
			Employee obj = new Employee() ;
			obj.name = null;
			obj.name = "Tom" ;
			
			int numb [] = new int [2] ; //here 2 is the size and we are storing the data in the 3rd array memory
			numb [3] = 1000 ;
		}
		catch (Exception y) {
			System.out.println("default exception help ");
			y.printStackTrace();
		}
//		catch (ArithmeticException a ) { // ArithmeticException is the class present in java 
//		System.out.println("ae is coming ");
//		a.printStackTrace();}
//		catch (NullPointerException r) { // NullPointerException is the class present in java 
//		r.printStackTrace();
//		System.out.println();}
//		catch (ArrayIndexOutOfBoundsException t) {
//		t.printStackTrace(); 
//		System.out.println("Array handeled");}
		
		
		
		System.out.println("Byee!!! ");
	}

}

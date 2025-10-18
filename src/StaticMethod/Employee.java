package StaticMethod;

public class Employee {
	
	public void getMail() {
		System.out.println("get mail ");
	}
	public static void sendmail () {
		System.out.println("send mail ");
	}

	public static void main(String[] args) {
		
		Employee e1 = new Employee ();
		
		//1.how to access non-static method : need to create the object of the class 
		e1.getMail();
		System.out.println();
		
		//2.how to access static method 
		//a) calling it directly  
		sendmail();
		
		//b) call using the class name 
		Employee.sendmail(); //preferred method 
	
	
	
	}

}

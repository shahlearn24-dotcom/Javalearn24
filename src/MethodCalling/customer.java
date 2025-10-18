package MethodCalling;

// Static --> Static : No object creation : call it using class name directly 
// Non-Static --> Non-Static : direct calling 
// Non-Static --> Static: no object creation : call it using class name directly 
// Static --> Non-Static : create the object / use call by reference 

public class customer {
	String name ;
	int age ;
	
	public void sendMail () {
		System.out.println("send mail ");
		System.out.println(name);
		System.out.println(age);
		
	}
	public static void getMail () {
		System.out.println("get mail ");
		customer a1 = new customer ();
		a1.name = "Blinders" ;
		a1.age = 77 ;
		
		a1.sendMail();
	
	}
	public static void main(String[] args) {
		
		customer.getMail();
		
		
		
	}

}

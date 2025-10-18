package ClassConcept;

public class FinalStaticClass {
	//non static variable,instance variable
	String name;
	int price;
	String liciencenum ;
	String model ; 
	
	//static variable or class variable
	final static int wheels = 4 ; //Object will never hold static property 

	public static void main(String[] args) {

		int days = 7; //this is local variable ,it cannot be static 
		days = 10;
		int salary = days * 100;
		System.out.println(salary);
		
		
		FinalStaticClass c1 = new FinalStaticClass (); //object creation or instantiation 
		c1.name="BMW" ;
		c1.price=60;
		c1.liciencenum ="ABC123";
		c1.model="Q7";
		c1.price=70;
		
		FinalStaticClass c2 = new FinalStaticClass ();//object creation or instantiation 
		c2.name="Mercedes" ;
		c2.price =23000000;
		c2.liciencenum ="E123";
		c2.model="Maybach";
		
		FinalStaticClass c3 = new FinalStaticClass ();//object creation or instantiation 
		c3.name="HONDA" ;
		c3.price =15;
		c3.liciencenum ="FGH123";
		c3.model="Jazz";
		
		
		System.out.println(c1.name+" "+c1.price+ " "+c1.liciencenum+" "+c1.model+" "+FinalStaticClass.wheels );
		System.out.println(c2.name+" "+c2.price+ " "+c2.liciencenum+" "+c2.model+" "+FinalStaticClass.wheels );
		System.out.println(c3.name+" "+c3.price+ " "+c3.liciencenum+" "+c3.model+" "+FinalStaticClass.wheels );
		
		
		//how to access static variable ?
		//1.access directly 
		System.out.println(wheels);
		//2.using the class name .
		System.out.println(FinalStaticClass.wheels); //access using the class name 
		//3.using the object reference name .
		System.out.println(c1.wheels);
		
		
		
		
		
				
		
		
		
		
	}

}

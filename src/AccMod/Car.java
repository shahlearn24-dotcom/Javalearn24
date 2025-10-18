package AccMod;

public class Car {
	// Access modifiers : can be applied on data members of the class 
	// data members : var + members 
	
	public String name ;
	private int price ;
	protected String model ;
	String licNumber ;
	
	public void test () {
		System.out.println("public --car access");
	}
	private void pri () {
		System.out.println("Private method calling from car");
	}
	protected void mod () {
		System.out.println("Protected calling from car ");
	}
	void test1 () {
		System.out.println("default access");
	}

	public static void main(String[] args) {
		Car c = new Car() ;
		c.name = "BMW";
		c.price = 30;
		c.model = "ABC";
		c.licNumber = "12345";
		
		System.out.println("+++++++++++++++");
		c.test();
		c.mod ();
		c.pri();
		c.test1();		
	
		
		
		
			
	}

}

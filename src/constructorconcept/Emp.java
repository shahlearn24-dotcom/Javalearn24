package constructorconcept;

public class Emp {
	
	String name ;
	int price ;
	String licenseNumber;
	String model ;
	final static int wheel = 4  ;
//	no car info -no need to create the object : no default constructor
//	public static
	
	public Emp(String name, int price) {
		this.name = name;
		this.price = price;
	}

	public Emp(String name, int price, String licenseNumber) {
	this.name = name;
	this.price = price;
	this.licenseNumber = licenseNumber;
	}

	public static void main(String[] args) {
		Emp a1 = new Emp("Honda",29000000 );
		Emp a2 = new Emp("Maybach", 37000000, "Abc1265443xyz") ;
		
		System.out.println(a1.name+" "+a1.price+" "+wheel);
		a1.name = "Volkswagen" ;
		System.out.println(a1.name+" "+a1.price+" "+wheel);
		
		System.out.println(a2.name+" "+a2.price+" "+a2.licenseNumber+" "+wheel);
	}

}

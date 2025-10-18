package FunctionsConcept;

public class Testing {
	// Method overloading :Poly(Many)+Morphism (forms):Compiletime(static) Polymorphism/binding
	//within the same class when you have multiple methods
	//1.with the same name .
	//2.with the different number of parameters .
	//3.with different sequence of the parameters 
	//4.return type does not matter .
	

	public void test () { //0 para
		System.out.println("test method ");
	}
//	public int test () { //0 para
//		System.out.println("test method ");
//		return 100;
	
	public void test (int a) {//1 para
		System.out.println("test method "+ a);
	}
	public void test (String a) {//1 para
		System.out.println("test method "+ a); }
	
	public void test (int a, String b) {//2 para
		System.out.println("test method "+a+b);
	}
	public void test (int a, int b) {//2 para
		System.out.println("test method "+a+b);
	}
	public void test (String b,int a) {//2 para
		System.out.println("test method "+a+b);
	}
	
	//USE CASE
	
	//1.LOGIN :
	
	public void login () {
		
	}
	public void login (String user ,String psw ) {
		
	}
	public void login (String user ,String psw, int otp ) {
		
	}
	public void login (String user ,String psw ,String SocialMedia) {
	
	}
	// SEARCH :
	
	public void search () {
		
	}
	public void search (String name ) {
	System.out.println(name);
	}
	public void search (String name,String brand ) {
		
	}
	public void search (String name,String brand, int price) {
		
	}
	
	//PAYMENT :
	public void makePayment (String UPI) {
		
	}
	public void makePayment (String CC,int cvv, int otp ) {
		
	}
	public void makePayment (String un,String psw, int otp ) {
		
	}
	
	//BOOKING UBER :
	 public void booking (String st,String end ) {
		 System.out.println(st + end );
	 }
	 public void booking (String st,String end ,String carType) {
	 }
	 public void booking (String st,String end ,String carType,int passangers) {
	 }
	
	
	public static void main(String[] args) {
		Testing obj = new Testing() ;
		obj.test();
		obj.test(10);
		obj.test("Akash") ;
		obj.search("AkashS");
	}

}

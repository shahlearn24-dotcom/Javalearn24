package OOP_Inheritance;

public class bmw extends car{
	
//	int speed = 200 ;
	
	//Note : for every Inheritance we should follow "Is A relationship idea of applying "(is nessasary)
	
	//method overriding : poly+morphism : dynamic (runtime) 
	// when we have a method in the parent class and the same method in the child class .
	// 1.with the same name 
	// 2.with the same number of the parameters
	// 3. with the same type of return 
	// use "@override" annotation for overridden methods
	//
	
	@Override
	public void start () {
		System.out.println("BMW -- start");  
	}
	public void autoparking () {
		System.out.println("BMW-- autoparking "); 
	}
	@Override
	public void engine () {
		System.out.println("BMW  --- engine ");	
	}
	// Parent static --child static -- method hiding : **
//	public static void billing () {  
//		System.out.println("BMW____billing");
//	}
	
//	private void locking () {
//		System.out.println("BMW------locking");
//	}
//	
	
	
}

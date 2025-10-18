package TestingKeywords;


public class Car1 {

	int speed = 100 ;
	
	public Car1 () {
	System.out.println("Default -Parent -- const----");	
	}
	
	public Car1 (int i) {
		System.out.println("Parent Param -"+i);	
	}
	
	public void start () {
		System.out.println("-----Car1 START--------");
	}
	public void stop() {
		System.out.println("-----Car STOP-------- ");
	}
	
	
	
}

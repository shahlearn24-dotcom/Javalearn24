package OOP_Inheritance;

public class car extends vehicle {
	
	int speed = 100 ;
	
	public void start () {
		System.out.println("car -- start");
	}
	public void stop () {
		System.out.println("car --stop ");
	}
	public void refuel () {
		System.out.println("car -- refuel");
	}
	
	@Override
	public void engine () {
		System.out.println("car --- engine ");
		
	}
	//Static method can be overloaded but cannot be overridden **
	public static void billing () {
		System.out.println("car____billing");
	}
	
	
	// Private method cannot be overridden **
	private void locking () {  //private method cannot be accessed out of the class
		System.out.println("car------locking");
	}
	public void llocking () {  //by this method we are trying to make above locking method visible 
		locking();            // out of the class . (encapsulation)
	}
	
}

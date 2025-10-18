package ClassConcept;

public class User1 {

	public int getBill(String name) { //getBill is the function name(write in camel cases) 
		System.out.println("getting bill amt - " + " "+name );
		if (name.equals("tom")) {
			return 1300;
		}
		else {System.out.println("NO DATA");
			return-1;
		}
	}
	public static void main(String[] args) {
		User1 a1 = new User1() ;
		int b1 =a1.getBill("tom"); 
		System.out.println(b1);
		
		

	}

}

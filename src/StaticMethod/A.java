package StaticMethod;

public class A {

	public static void main(String[] args) {
		System.out.println("A main ");	
		// calling b class main method 
		String test [] = {"chrome","firefox","safari","opera"};
		
		B.main(test);
		
	}

}

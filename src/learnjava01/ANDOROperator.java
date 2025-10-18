package learnjava01;

public class ANDOROperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//AND : & &&
		//OR: | ||
		
		boolean c1 = false;
		boolean c2 = false;
		boolean c3 = true;
		boolean c4 = false;
		
		if(c1 & c2 & c3 & c4) {  //if will search for false if one false all will be false 
			System.out.println("Hello selenium "); 
		}
		
		else {
			System.out.println("Bye selenium");
		}
		
		if (c1 && c2 && c3 && c4 ) {
			System.out.println("Hello java");
		}
		else {
			System.out.println("Bye java");
		}
		
		//in below case: if will search for true if one true all will be true
		
		if ( c1 | c2 | c3 | c4 ) {    // OR is opposite of & (it finds true and moves to else)
			System.out.println("Hello python "); 
		}
		else {
			System.out.println("Bye python ");
		}
		
		if (c1 || c2 || c3 || c4 ) {
			System.out.println("Hello Naveen ");//short circuit wil happen in c1 itself 
		}
		else {
			System.out.println("Bye naveen ");
		}
		
		System.out.println("++++++++++++++++++++++++++++++++");
		
		//practise & / && / | (OR) / || (OR)
		
		boolean d1 = false;
		boolean d2 = false;
		boolean d3 = false;
		boolean d4 = true;
		
		if (d1 & d2 & d3 & d4 ) {
			System.out.println("to print true"); //if anyone statement is false then false will be printed 
		}
		else {
			System.out.println("to print false");
		}
		if (d1 && d2&& d3 && d4 ) {
			System.out.println("print again true");
		}
		else {
			System.out.println("PRINT AGAIN FALSE ");
		}
		
		if ( d1 | d2 | d3 | d4 ) {
			System.out.println("PRINT OR TRUE"); //if anyone is true only true statement will be printed 
		}
		else {
			System.out.println("PRINT OR FALSE ");
		}
		
		if ( d1 || d2 || d3 || d4 ) {
			System.out.println("PRINT OR TRUE1"); //if anyone is true only true statement will be printed 
		}
		else {
			System.out.println("PRINT OR FALSE ");
		}
		
		
		
		
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
	}

}

package MethodCalling;

public class testing1 {
	
	public void a1 (testing1 r1) {    //non static
		System.out.println("a1 print method ");
		testing1.b1(r1);  //call static 
	}
	public void a2 (testing1 t1) {    //non static
		System.out.println("a2 print method ");
		testing1.b3(t1); //call static 
	}
	public void a3 () {      //non static
		System.out.println("a3 print method ");
	}
	public static void b1 (testing1 w1) {  // static
		System.out.println("b1 print method ");
		w1.a2(w1); // call non-static 
	}
	public static void b2 () {      // static
		System.out.println("b2 print method ");
	}
	public static void b3 (testing1 y1) {      // static
		System.out.println("b3 print method ");
	}
	public static void main(String[] args) {
		testing1 e1 = new testing1 ();
		e1.a1(e1);
	}

}

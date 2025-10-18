package learnpractise;

public class testing1 {
	
//	a1 print method 
//	b1 method 
//	a2 print method 
//	b3 method 
	public void a1 (testing1 w1){
	System.out.println("a1 print method ");
	testing1.b1(w1);
	}
	public void a2 (testing1 r1){
		System.out.println("a2 print method ");
		testing1.b3(r1);
	}
	public void a3 (){
		System.out.println("a3 print method ");
	}
	public static void b1 (testing1 e1){
		System.out.println("b1 print method ");
		e1.a2(e1);
	}
	public static void b2 (){
		System.out.println("b2 print method ");
	}
	public static void b3 (testing1 t1){
		System.out.println("b3 print method ");
	}

	public static void main(String[] args) {
		testing1 q1 = new testing1 ();
		q1.a1(q1);
		
	}

}

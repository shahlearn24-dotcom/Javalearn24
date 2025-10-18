package MethodCalling;

public class testing {
	
	public void m1 (testing p1) {
	System.out.println("m1 print method ");	//
	testing.t1 (p1) ;
	}
	public void m2 (testing e1) {
		System.out.println("m2 print method ");
		testing.t3 (e1) ;
		
	}
	public void m3 () {
		System.out.println("m3 print method ");
	}
	public static void t1 (testing w1 ) {
		System.out.println("t1 method ");//
		w1.m2(w1);
	}
	public static void t2 () {
		System.out.println("t2 method ");
	}
	public static void t3 (testing r1 ) {
		System.out.println("t3 method ");
	}

	public static void main(String[] args) {
		testing obj = new testing () ;
		obj.m1(obj);
	
	}

}


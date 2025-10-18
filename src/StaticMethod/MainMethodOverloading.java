package StaticMethod;

public class MainMethodOverloading {
	
	//main method can be overloaded 
	//but jvm will always check psvm : String [] --> this is mandatory 

	public static void main(String a[]) {
		System.out.println("this is my main method ");
		MainMethodOverloading.main(20);
	}
	public static void main(int a [] ) {
		System.out.println("main" + a );
	}
	public static void main(int a ) {
		System.out.println("hello main -" + " " + a+"Rs" );
	}
	public static void main(int a,int b ) {
		System.out.println("main" + a +b );
	}
	public static void main(int a,String b ) {
		System.out.println("main" + b );
	}

}

package ExceptionHandling;


public class Calculator {
	public static void que (int a , int b ) {
		int c = a/b ;
		System.out.println(c);
	}

	public static void main(String[] args) {
		try { 
			que(2, 0);
		}
		catch (ArithmeticException w ) {
			System.out.println("handelded");
		}
		que(10, 5);
		que(20, 10);
		que(50, 25);

	}
}


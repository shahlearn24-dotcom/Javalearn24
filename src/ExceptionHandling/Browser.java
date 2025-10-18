package ExceptionHandling;

public class Browser {

	public static void main(String[] args) {
		System.out.println("Open browser ");
		
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		System.out.println("close browser ");
	}

}

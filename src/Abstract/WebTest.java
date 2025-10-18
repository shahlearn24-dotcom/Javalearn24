package Abstract;

public class WebTest {

	public static void main(String[] args) {
		Login lp = new Login (10, 20);
		
		
		lp.title();
		lp.url();
		
		lp.displayLogo();
		lp.displayLoadingTime();
		lp.doLogin("admin", "admin123");
		Page.footers();
		
		System.out.println(lp.price);
		
		System.out.println("____________________");
		
		//top casting -
		//child class object can be referred by abstract class reference variable 
		
		 Page p = new Login();  //reference type check will be applied 
		 p.title(); 
		 p.url();
		 p.displayLoadingTime(); //overridden method 
		 p.displayLogo(); 
		 System.out.println(p.price); //parent price will be counted 
		 
		
		
		
		
		
		
		
	}

}

package StringConcept;

public class StringConcept {

	public static void main(String[] args) {
		
		//this is called String literal 
		String st = "Selenium" ;
		String s2 = "Selenium" ; //s2 will be pointing to Selenium (and this will be case sensitive)
		
		//new :
				String s1 = new String ("testing") ;
				String s3 = "Selenium" ;
				String s4 = "Selenium" ;
				
				System.out.println(s3==s4);
				System.out.println(s3==s1);
				System.out.println(s3.equals(s1));
				System.out.println(s3.equals(s4));
				
				
		
	}

}

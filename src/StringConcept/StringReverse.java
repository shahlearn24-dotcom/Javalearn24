package StringConcept;

public class StringReverse {
	//Do not solve the problem in the main method 
	//We should avoid writing business logic in the main method 
	public static String reverse (String str ) {
		int len;
		try {
			len = str.length();
		}
		catch (NullPointerException e )  {
			return str ;
		}
		// len is 1 check 
		if ( len == 0) {
			return  str ;
		}
		// len is 1 check 
		if ( len ==1) {
			return  str ;
		}
		String rev = "";
		
		for (int i = len-1; i>=0 ; i-- ) {
		rev = rev + str.charAt(i);
		}
		return rev;
	}
	public static void main(String[] args) {
		
		String s1 = reverse ("SELENIUM");
		System.out.println(s1);
		s1 = reverse ("12345678");
		System.out.println(s1);
		s1 = reverse ("a");
		System.out.println(s1);
		s1 = reverse (null);
		System.out.println(s1);
		
		
	}

}

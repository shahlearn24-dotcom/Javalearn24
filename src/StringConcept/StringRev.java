package StringConcept;

public class StringRev {
	public static String reverse (String sr) {
		int lin = sr.length();
		String qwe = "";
		for (int a = lin-1 ; a>=0; a--) {
			qwe = qwe+ sr.charAt(a);
		}
		return qwe ;
	}
	
	
	public static void main(String[] args) {
		String s1 = reverse ("Selenium");
				System.out.println(s1);
	}
	

}

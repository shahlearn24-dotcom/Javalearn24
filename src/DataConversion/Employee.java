package DataConversion;

public class Employee {

	public static void main(String[] args) {
		
		String x = "100";
		System.out.println(x+20); //answer is 10020 
		
		//Converting String to integer 
		int i = Integer.parseInt(x);
		System.out.println(i+20); //here String is converted to int 
		
		//Converting 200A to int by removing A
		String a = "200A" ;
		int b = Integer.parseInt(a.replace("A", ""));
		System.out.println(b+20);
		
		String c = "330ZZ";
		int d = Integer.parseInt(c.replace("ZZ", ""));
		System.out.println(d+40);
		
		String e = "440SSSS" ;
		int f = Integer.parseInt(e.replace("SSSS", ""));
		System.out.println(f+50);
		
		String g = "550qqqq";
		int h = Integer.parseInt(g.replace("qqqq", ""));
		System.out.println(h+20);
		
		//String to double 
		String j = "122.50";
		double k = Double.parseDouble(j);
		System.out.println(k+10);
		
		//to convert int to String we will use .valueof class 
		
		int y = 100 ;
		String z = String.valueOf(y);
		System.out.println(z+20);
		
		//Convert double to String 
		
		double a1 = 20.20 ;
		String b1 = String.valueOf(a1) ;
		System.out.println(b1+55);
		
		//Convert String to boolean in if else .
		
		String remote =  "true"; 
		//"true" ---> true
		if (Boolean.parseBoolean(remote)) {
		System.out.println("run test cases ");	
		}
		else {
			System.out.println("ignore test cases ");
		}
		
		//convert boolean to String 
		//false---> "false"
		boolean flag = false ;
		String fg = String.valueOf(flag);
		System.out.println(fg+20);
		System.out.println(fg.length());
		
		System.out.println(Long.MIN_VALUE); //check min Long value 
		System.out.println(Long.MAX_VALUE);
		System.out.println(Byte.SIZE); //Byte size check 
		
		
		
		
		
	}

}

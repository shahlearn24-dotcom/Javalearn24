package ClassConcept;

import learnjava01.Switchbreakcase;

public class function {
	
	public String trainername () {
		System.out.println("This is my trainer name");
		String a1 = "Bhaudya" ;
		return a1 ;
	}
	public int addpaise (int a,int b,int c,int d) {
		System.out.println("total payment of the vendors ");
		int s1= a+b+c+d ;
		return s1 ;
	}
	public boolean mybrowser (String browsername) {
		System.out.println("launch browser- " + browsername );
		boolean d1 = true ;
		
		if (browsername.equals("chrome")) {
			System.out.println("chrome is loading ...");
		}
		else if (browsername.equals("firefox")) {
			System.out.println("launch firefox browser ");
		}
		else {
			System.out.println("check the browser name ");
			d1= false ;
		}
		return d1 ;
	}
	
	public boolean justBrowser (String nameBrowser) {
		System.out.println("browser by switchcase ");
		boolean q1 = true ;
		
		switch (nameBrowser.toLowerCase().trim()) {
		case "chrome":
		System.out.println("launch chrome");
			break;
		case "firefox":
			System.out.println("launch firefox");
				break;

		default: System.out.println("print the right browser");
			q1= false;
		}
		return q1 ;
	}
	


	public static void main(String[] args) {
		
		function q1 = new function ();
		String r1= q1.trainername ();
		System.out.println(r1);
		
		int w1= q1.addpaise(98, 87, 77, 91) ;
		System.out.println(w1);
		
		boolean t1 = q1.mybrowser ("firefox");
		System.out.println(t1); 
		
		boolean y1=q1.justBrowser("CHROME");
		System.out.println(y1);
	
	}
	

	}


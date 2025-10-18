package learnjava01;

public class LoopsConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//note: break keyword can be used in switch case and loop concept
		//print 1-10 
		
		//use cases for while loop 
		// when number of iterations are not fixed 
		// infinite scrolling on facebook ,instagram,
		// calender -while booking any train or flight using goibibo/skyscanner/etc 
		// web table with pagination 
		// searching for a specific product on Amazon/firefox (how long wil the product take to appear)
		// wait for page loading ..(we dont know how long wil it take to load the page )
		
		
	
		//use cases for for loop 
		// when numbers of iteration are fixed 
		//  with Array with Arraylist 
		//Month drop/ day drop-down 
		// Number of footers 
		//Menu -Sub menu handling 
		
		// 1.while loop
		
		int i = 1;
		while (i<=10){                 //here in the parentheses comes true or false conditions
		System.out.println(i);
		i++; } //can also write as ++i / i=i+1
		
		
		while(true) {
			System.out.println("Byee");
			break ;
		}
		System.out.println("hello java");
		
		int t = 1;
		while (t<=10) {
			System.out.println(t);
			if(t==5) { //if condition in the parentheses is satisfied then hii will be printed 
				System.out.println("hii");
				break;
			}
			t++;
		}
		int a = 1;
		while(a<=20) {
		System.out.println(a);
		if (a % 5==0 ) {
			System.out.println("Hello!!");
			}
		a++;
			}
		System.out.println("++++++++++");
		
		int a1 = 1;
		while(a1<=10) {
			if ( a1 % 2==1) {
				System.out.println(a1 +" num is a odd number . ");
			}
			a1++;
		}
		
		double a3 = 1.1;
		while (a3<=5.1) {
			System.out.println(a3);
			a3++;
		}
		
		System.out.println("+++++++++++");
		
		char b1 = 'a';
		while ( b1 <= 'z' ) {
			System.out.println(b1 + "=" + (byte)b1 );
			b1++ ;
		}
		System.out.println("@@@@@@@@@@@");
		
		
		char b2 = 'A';
		while ( b2 <= 'Z' ) {
			System.out.println(b2 + "=" + (byte)b2 );
			b2++ ;
		}
			
			// 2.For loop 
			for (int q1 = 1; q1<=10 ; q1++ ) {
				System.out.println(q1);
			}
			
			System.out.println("+++++");
			
			for (int m=1 ; m<=10 ; m++) {
				if (m%2==0) {
					System.out.println(m);
				}
			}
			
			for(char ca='A';ca<='Z';ca++) {
				System.out.println(ca);
			}
			
			for (char ca ='a'; ca<='z'; ca++) {
				System.out.println(ca);
			}
			
			System.out.println("########");
			//10 to 1
			
			for(int u=10; u>=1; u-- ) 
			{
				System.out.println(u);
			}
			System.out.println("!!!!!!!");
			
			int z = 10;
			while (z>=-10) {
				System.out.println(z);
				z--;
			}
			
			System.out.println(" ++++++++++++++");
			
//			int e1 = 20;
//			while (e1>=-20) {
//				System.out.println(e1);
//				e1--;
			
			
			int x = 10;
			do {
				System.out.println(x);
				x--;
			}
			while (x>=20) ;
			System.out.println("----------");
			
			int w = 1;
			do {
				w++;
				System.out.println(w);
			}
			while (w<=10) ;
		
			
			
			
			
			
	}
}
			
		




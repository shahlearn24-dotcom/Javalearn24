package learnjava01;

import java.util.Arrays;

public class ArraysConcept {

	public static void main(String[] args) {
		
		//Array is the collection/data structure of similar type of values .
		//AIOB - Array Index Out Of Bounds Exception
		// In Java there is no concept of negative index hence as per below eg 0-5 will be 
		// min and the max range .
		// To print all the values we will use in the index we will use for loop concept .
		
		//Limitation of Array : a) size is fixed hence they are static Array(in which size of the .length wil be 
		// fixed .)eg.no of Month /days ,Menu in Myntra /Categories ,total no of Footers in a website.-to overcome 
		//we have Dynamic Array .
		
		//b) It can store only similiar type of family data .- To overcome we have Object array,ArrayList with
		//Generics .
		

		

		int i1 = 10;
		i1= 20;
		i1 = 30;
		System.out.println(i1);
		
		int i[]= new int[6];
		i[0]=10;
		i[1]=20;
		i[2]=30;
		i[3]=40;
		i[4]=50;
		i[5]=60;
		
		System.out.println("length = "+ i.length);
		System.out.println("Li =" + " "+0);
		System.out.println("Hi = "+ (i.length-1));
		System.out.println(i[0]);
		System.out.println(i[3]);
		System.out.println(i[5]);
		System.out.println(Arrays.toString(i));//"Arrays" is the inbuilt class and "toString" is the method **
		
		// Using for loop concept .
		System.out.println("**************");
		// Below is the example of Index loop in which "b" denotes index .**
		
		for (int b=0; b<=i.length-1; b++ ) {
			System.out.println(i[b]);
		}
		System.out.println("____________");
		// for each formula / enhanced for loop /advance loop **
		// say "e" go to i
		
		for (int e : i ) {
			System.out.println(e);
		}
		
		System.out.println("-----------");
		
		for (int f : i) {
			System.out.println(f);
		}
		
	
		
		//System.out.println(i[6]);AIOB (Array Index Out Of Bounds Exception)
		// length(5) = Hi+1 (4+1)
		// Hi(highest)= Length-1 (5-1)
		// Li(lowest)= 0
				
		
		int a[] = new int [50];
		a[0] =1000;
		a[3] = 2000;
		System.out.println(a[0]);
		System.out.println(a[1]);
		System.out.println(a[2]);
		System.out.println(a[3]);
		
		int q[] = new int [5];
		q[0] = 100;
		q[1]=200;
		q[4]=500;
		System.out.println(q[4]);
		System.out.println(Arrays.toString(q)); //[100,200,0,0,500]
		
		double w []= new double [10];
		w[0] = 50.1;
		w[1]= 55.1;
		w[2]= 60.1;
		
		System.out.println("+++++++++++++++++++++");
		for (double y1 : w ) {
			System.out.println(y1);
		}
		 System.out.println("))))))))))))))"); //for each loop 
		for (double u1 : w ) {
			System.out.println(u1);
		} 
		
		System.out.println(Arrays.toString(w));
		System.out.println(w[1]+w[2]); //calculation 
		
		char r [] = new char [5];
		r [0]= 'z';
		r[1] = 'x';
		r[3]='*';
		System.out.println(Arrays.toString(r));

		// for each formula 
		for (char v:r) {
			System.out.println(v);
		}
		
		String browser[]= new String[5];
		browser[0]="Chrome" ;
		browser[1]="Firefox" ;
		browser[2]="Edge" ;
		browser[3]="Safari" ;
		browser[4]="Opera" ;
		
		System.out.println(Arrays.toString(browser)); //logging to see all 
		System.out.println(browser.length);
		System.out.println(browser[3]);
		System.out.println("__________________");
		for (String t:browser ) {
			System.out.println(t);
			if (t.equals("Edge")) {
				System.out.println("Launch Edge Browser");
				break;

			}
		}
		
		//Object is the superclass of all the classes in java by default.
		//Object Array: -name(String),age (int), salary (double),gender(char) ,is permanant (boolean)
		System.out.println("______________________________");
		
		Object empdata []= new Object [6];
		empdata [0] = "Tapasya";
		empdata [1] = 22;
		empdata [2] = 17500.00;
		empdata [3] = 'M';
		empdata [4] = true;
		empdata [5] = "Yamunanagar,UK";
		
	for (Object o : empdata ) {
		System.out.println(o);
	}
	
	System.out.println(Arrays.toString(empdata));
		
		
	Object a1[] = new Object [4] ;
	a1[0] = true;
	a1[1] = "Kings Palace ";
	a1[2] = 'F';
	a1[3] = 1201201;
	
	for (Object b1 :a1 ) {  //this is for each 
		System.out.println(b1);
	}
	
	System.out.println(Arrays.toString(a1));
	
	System.out.println("__________"); //for each loop 
    for (Object t1 : a1) {
    	System.out.println(t1);
    }	
	
			
		
		
		
		

		
		

	}

}

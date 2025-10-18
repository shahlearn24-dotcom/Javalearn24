package learnjava01;

import java.util.Arrays;

public class ArrayLiterals {

	public static void main(String[] args) {
		
		//ArrayLiterals : Static array when we are sure about howmany values are there
		// but number of elements are already known 
		
		int num [] = {10,20,30,40,50} ;
		System.out.println(Arrays.toString(num));
		System.out.println(num[0]);
		System.out.println(num [3]);
		
		//New keyword(when we are not sure how many elements are there we use new )
		int q [] = new int [10]; {
		q[0] = 10;
		q[1]=20;
		q[2]=30;
		q[3]=40;
		System.out.println(q[2]);
		q[4]=50;
		q[5]=60;
		System.out.println(Arrays.toString(q));
		}
		
		double w[] = {1.0,2.0,3.0,4.0,5.0,6.0,7.0};
		
		System.out.println(Arrays.toString(w));
		System.out.println(w.length);
		
		String shib[] = {"Chrome","Firefox","Edge","Safari"};
		System.out.println(Arrays.toString(shib));
		System.out.println(shib.length);
		shib[0] = "Chromium";
		System.out.println(Arrays.toString(shib));
		
		System.out.println("++++++++++++");
		
		Object r1[]= {"Tom Cruise",30,12.55,'m',false}; //0-4
		System.out.println(Arrays.toString(r1));
		System.out.println(r1.length);
		
//		r1[5] = "Bangalore";
//		System.out.println(Arrays.toString(r1)); //AIOB
		r1[4]= true; 
		r1[3]='f';
		System.out.println(Arrays.toString(r1));
		
		System.out.println("<<<<<<<<<<<<");
		
		for (Object r2 : r1 ) {  //for each 
			System.out.println(r2);
		}
		
		for (int r3 : q ) { // //for each 
			System.out.println(r3);
		}
		
		//1 for each in reverse order -variable "number"
		System.out.println("%%%%%%%%%%%%%%");
		
		int number []= {3,4,5,6,7,8,9};
		for (int k = number.length-1; k>= 0 ; k--) {
			System.out.println(number[k] ); }
		
		//2
		
		int mob []= {8,6,5,7,8,9,8,3,7,3} ;
		for(int k1= mob.length-1; k1>=0; k1--) {
			System.out.println(mob[k1]);
		}
		System.out.println("!!!!!!!!!!!!!!!!");
		
		//double w[] = {1.0,2.0,3.0,4.0,5.0,6.0,7.0}; (above written)
		for (int w1 = w.length-1; w1>=0.0 ; w1--) {
			System.out.println(w[w1]) ;
		}
		
		//String shib[] = {"Chrome","Firefox","Edge","Safari"};
		
		for (int shib1 = shib.length-1; shib1>=0; shib1--) {
			System.out.println(shib[shib1]);
		}
		
		//Object r1[]= {"Tom Cruise",30,12.55,'m',false};
		System.out.println("!!!!!!!!!!!!!!");
		
		for (int r2 = r1.length-1; r2>=0; r2-- ) {
			System.out.println(r1[r2]);
		}
		// for each loop 
		
		int z1[] = {100,200,300,400,500,600,700 } ;//0-6
		for (int z3 : z1 ) {
			System.out.println(z3);
		}
		System.out.println("@@@@@@@@");
		
//		int z4 = z1.length-1; //reverse for each loop -method 1
//		for (int z5 : z1 ) {
//			System.out.println(z1[z4]);
//			z4--;
//		}
		
		System.out.println("&&&&&&&&&&");
		
		// to use z5 below is method 2
		
		int z4 = z1.length-1 ;
		for (int z5 :z1 ) {
			z5=z4 ;
			System.out.println(z1[z5]);
			z4--;
		}
		
		//Object r1[]= {"Tom Cruise",30,12.55,'m',false}; 0-4
		int r2 = r1.length-1 ;
		for (Object r3 : r1) {
			System.out.println(r1[r2]);
			r2--;
		}
		
		//double w[] = {1.0,2.0,3.0,4.0,5.0,6.0,7.0}; (above written)
		//for each reverse method 1
		int w9 =w.length-1 ; 
		for (double w8 : w ) {
			System.out.println(w[w9]);
			w9--;
		}
		
		//String shib[] = {"Chrome","Firefox","Edge","Safari"}; //method 1 for each reverse 
		int sh = shib.length-1 ;
		for (String sh1 : shib ) {
			System.out.println(shib[sh]);
			sh-- ;
		}
		
		Object a1 [] = {10,'$',30.33,'M',50,"Akash","Shah",true} ;
		
		System.out.println(Arrays.toString(a1));
		
		for (Object a2 : a1 ) { //for each loop
			System.out.println(a2);
		}
		System.out.println("______________"); //for each loop reverse (method 1)
		int a3 = a1.length-1 ;
		for (Object a4 : a1) {
			System.out.println(a1[a3]) ;
			a3--;
		}
		
		
		
		int c1 [] = {10,20,30,40,50,60,70} ; //0-6
		System.out.println(c1.length-1);
		
		for (int c2 : c1 ) { //for each loop
			System.out.println(c2);
		}
		
		String d1 [] = {"Shah","Akash","Brian","Shanaya"} ;
		
		System.out.println(Arrays.toString(d1)); 
		for(String d2 : d1 ) { //for each loop 
			System.out.println(d2);
		}
		
		int e1 [] = {11,12,13,14,15,16,17} ; //for each loop 
		for (int e2 : e1 ) {
			System.out.println(e2);
		}
		System.out.println(Arrays.toString(e1));
		
		char f1 [] = {'S','H','A','H','A','K','A','S','H'};
		for (char f2 : f1 )  {  //for each loop 
			System.out.println(f2);
		}
//		for (char f3 : f1 ) {
//			System.out.println(f3); 
		
		
		
		
		
		}
		}
		
		
	



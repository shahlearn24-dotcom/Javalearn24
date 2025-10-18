package learnjava01;

import java.util.ArrayList;

public class ArraylistConcept { //AND ArrayList with VC and PC

	public static void main(String[] args) {
		// Arraylist --default class with methods 
		//Dynamic Array -- maintains the order -- it is index based arraylist 
		//Object is the superclass of all the classes 
		//Object is a non-primitive 
		
		
		ArrayList as = new ArrayList() ; //new Arraylist is the object we have created 
		
		as.add(102);//0
		as.add(103);//1
		as.add(104);//2
		as.add(105);//3
		
		System.out.println(as.size());
		as.add(106);//4
		
		System.out.println(as.size());
//		as.remove(2);
		System.out.println(as.get(2));
		System.out.println(as);
		//System.out.println(as.get(6));//IndexOutOfBoundsException
		
		//print all the value from arraylist :iterate the arraylist using for loop :
		//index for loop :
		
		for (int a =0; a<as.size(); a++) { // for each loop 
			System.out.println(as.get(a));
		}
		
		//for each loop 
		
		
		
		ArrayList<Integer> marklist = new ArrayList <Integer>(); //specify the generics
		
		marklist.add(70);//0
		marklist.add(65);//1
		marklist.add(48);//2
		marklist.add(85);//3
		marklist.add(90);//4
		marklist.add(40);//5
		
		System.out.println(marklist);
		System.out.println(marklist.size());
		
		ArrayList<Character> a = new ArrayList <Character>();
		
		a.add('a');
		a.add('b');
		a.add('c');
		a.add('d');
		a.add('e');
		System.out.println(a);
		System.out.println(a.size());
		
		ArrayList<Byte> a1 = new ArrayList <Byte> ();
		ArrayList<Short> a2 = new ArrayList <Short> ();
		ArrayList <Double> a4 = new ArrayList <Double>();
		
		ArrayList<String> a5 = new ArrayList <String> ();
		a5.add("Tom");
		a5.add("100");
		a5.add("true");
		a5.add("350.0");
		a5.add("A");
		System.out.println(a5);
		System.out.println(a5.size());
		
		for(String b : a5 ) { //for each loop
		System.out.println(b);
		}
		System.out.println("________________");
		//ArrayList as = new ArrayList() -->
		
		for(Object as1 : as ) {
			System.out.println(as1);
		}
		
		System.out.println("____________________");
		//ArrayList<Integer> marklist = new ArrayList <Integer>()
		
		for(Integer marklist1 : marklist ) {
			System.out.println(marklist1);
		}
		
		System.out.println("____________________");
		//ArrayList<Character> a = new ArrayList <Character>();
		for(Character a10 : a ) {
			System.out.println(a10);
		}
		System.out.println("____________________");
		// ArrayList<String> a5 = new ArrayList <String> ();
		for (String a11 : a5 ) {
			System.out.println(a11);
		}
		
		ArrayList <Object > d = new ArrayList<Object> (); 
		d.add("James Bond");
		d.add(true);
		d.add(33.33);
		d.add('d');
		d.add(48);
		d.add('$');
		
		System.out.println(d);
		
		for(Object d1: d) { //for each loop 
			System.out.println(d1);
		}
		System.out.println(d.size());
		
		System.out.println("_____________________________");//ArrayList With VC AND PC
		
        ArrayList<Integer> marklist2 = new ArrayList <Integer>(); //Default capacity --> VC =10 & PC=0
		
		marklist2.add(70);//0
		marklist2.add(65);//1
		marklist2.add(48);//2
		marklist2.add(85);//3
		marklist2.add(90);//4
		marklist2.add(40);//5 //VC (Virtual Capacity ) is 4 and PC (Physical Capacity) is 6
		
//		System.out.println(marklist2.size()); 
//		System.out.println(marklist2);
//		marklist2.remove(2);
//		System.out.println(marklist2.size());
//		System.out.println(marklist2);
//		//marklist2.remove(85);
//		System.out.println(marklist2);
//		marklist2.set(0,71) ; //replace 
//		System.out.println(marklist2);
		
		marklist2.add(0, 72); //replace by Index and Element (by ctrl+space )this wil shift all data down 
		System.out.println(marklist2);
		 
//		marklist2.set(1,68) ; //replace 
//		System.out.println(marklist2);
//		
		
		 ArrayList<Integer> mk = new ArrayList <Integer>(); //Default capacity --> VC =10 & PC=0
			
		 mk.add(1);//0
		 mk.add(2);//1
		 mk.add(3);//2
		 mk.add(4);//3
		 
		 mk.remove((Object)3); //this will remove the index 3 
		 System.out.println(mk);
		
		
		
		
		
		

      


		
		
		
	}

}

package learnjava01;

public class IncrementanddecrementOperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//post increment -
		
		int a = 1;
		int b = a++;
		
		System.out.println(a);
		System.out.println(b);
		
		int m = -99;
		int n = m++;
		
		System.out.println(m);
		System.out.println(n);
		
		int p = 1;
		System.out.println(p++);
		System.out.println(p); 
		
		//pre increment (all answer for variable will be same)
				
		int a1 = -999; 
		int a2 = ++a1;
		
		System.out.println(a1);
		System.out.println(a2);
		
		//post decrement below -
		
		int g = 2;
		int h = g--;
		
		System.out.println(g);
		System.out.println(h);
		
		//pre decrement -
		
		int x = 2;
		int y = --x;
		
		System.out.println(x);
		System.out.println(y);
		
		
		
	}

}

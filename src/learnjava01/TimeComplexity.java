package learnjava01;

public class TimeComplexity {

	public static void main(String[] args) {
		
		
		//Big oh = 0
		
		int n = 1;
		System.out.println(n);
		// Single statement without any loop this will always be 0(1)
		//constant time : 0(1)
		
		int a = 10;
		int b = 5;
		if (a>b) {
			System.out.println("hii");
		}
		else {
			System.out.println("Byee");
		}
		// in the above statement the code will run only once ,hence this will be said as 
		// 0 (1)
		
		
		int i = 10;
		for (int k=1; k<=i; k++) {
			System.out.println(k);
		}
		// 1+1+n+n+n = >3n+2 : Linear equation 
		// 3n+2 ==> --> n --> 0(n)
		
		int total = 1;
		while (total<=10) {
			System.out.println(total);
			if (total==5) {
				System.out.println("Hello!!");
			}
			total++;
		}    //1+n+n+n+1 --> 3n+2 --> 3n --> n--> 0(n)
		
		System.out.println("@@");
		
		//Following will be an example of two parallel loops 
		for (int q=1; q<=5; q++) {
			System.out.println("hello");
		}
		for (int w=1; w<=5; w++) {
			System.out.println("BYEE BRO"); 
		} // 1+n+n+n+1+n+n+n --> 2+6n -->6n--> 0(n)
		
		System.out.println("~~~~~~~~~~~~~~~~~~~~~");
		// Following is the example of nested loop where we will be doing multiplication for Big oh(0)
		
		for (int row=1; row<=10; row++) {
		for (int coloumn=1; coloumn<=10; coloumn++ ) {
			System.out.print(row+""+coloumn+" ");
		}
		System.out.println();
		}
		//(1+n+n+n) (1+n+n+n) -->(1+3n)(1+3n)-->1+3n+3n+9n^2-->9n^2+6n+1 (Quadratic equation)
		//9n^2+6n+1 -> 9n^2+6n -> 3n(3n+2) --> 9n^2--> n^2 --> 0(n^2)
		
		
		int e=1;
		int r=1;
		while (e<=10) {
			while(r<=10) {
				System.out.print(e+""+r+" ");
				r++;
			}
			System.out.println();
			e++;
		}
		//1+1(n+n+n)(n+n+n) ->2+(3n)(3n) ->2+9n^2 ->n^2		

		//New topic Binary Search 
		
		System.out.println("________________");
		
		String evenNumberList = "";
		for (int c=1; c<=100; c++) {
		 if (c % 2==0) {
			 evenNumberList = (evenNumberList + c + ",");
		 }
		}
		
		System.out.print(evenNumberList);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}

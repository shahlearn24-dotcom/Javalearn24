package learnjava01;

public class StringConcatenation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int a = 100;
		int b = 200;
		
		String x = "hello";
		String y = "Selenium";
		
		System.out.println(a+b);
		System.out.println(a+x);
		System.out.println(a+b+x+y);
		System.out.println(x+y+a+b);//helloselenium100200
		System.out.println(x+y+(a+b));
		System.out.println(a+x+b+y);
		
		double c = 12.33;
		double d = 22.33;
		System.out.println(c+d+x+y);
		System.out.println(c+d+x+y+a+b);
		
		float f1 = 11.2f;
		float f2 = 32.3f;
		System.out.println(x+y+f1+f2); //helloselenium11.232.3
		System.out.println(x+y+(f1+f2));
		
		char ch = 'a';
		System.out.println(x+ch);//helloa
		
		boolean flag = true;
		System.out.println(flag+x+y); //truehelloselenium
		
		int total = 1000;
		int fee = 200;
		System.out.println("Your total bill is :"+total);
		
		System.out.println("Your final amount :"+(total + fee)); //your final amount is 1200
		
		String p = "world";
		String mobile = "8657898373";
		System.out.println("mobile number is :"+ mobile );
		
		System.out.println(10+20+30+"hello"+"world");
		//System.out.println(12.33+23.44+"hello"+"world"+(10+20+30+));//35.77helloworld60
		
		
		
				
				
		
		
		
	}

}

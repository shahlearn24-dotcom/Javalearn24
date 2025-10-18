package learnjava01;

public class TypeCasting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Narrowing typecast(explicit)-byte>short>char>int>long>float>double
		//Widening typecast(implicit)-double>float>long>int>char>short>byte
		// -128 to 127 byte range 
		
		byte b1 = 10;
		byte b2 = 20;
		
		int b3 = b1+b2;
		System.out.println(b3);
		
		//-32768 to 32767 --implicit typecasting (Widening)
		short s1 = 1000;
		short s2 = 2000;
		
		int s3 = s1+s2;
		System.out.println(s3);
		
		int p =200;
		byte m = (byte) p ;
		System.out.println(m);
		
		short k = 1000;  // --explicit typecasting (Narrowing)
		byte n = (byte) k; //-24
		
		System.out.println(n);
		
		int total = -200;
		byte bill = (byte) total; //-56
		
		System.out.println(bill);
		
		
		System.out.println("------------------");
		byte price = 100;
		short p1 = price;
		int p2 = price;
		long p3 = price;
		float p4 = price;
		double p5 = price;
		
		System.out.println(price);
		System.out.println(p1);
		System.out.println(p2);
		System.out.println(p3);
		System.out.println(p4);
		System.out.println(p5);
		
		System.out.println("------------------");
		double bmi = 200.33;
		float bmf = (float) bmi;
		System.out.println(bmf);
		
		long bml = (long)bmi;
		System.out.println(bml);
		
		char ch = 'a';
		byte ci = (byte) ch; //97
		
		System.out.println(ci);
		
		long test = 98;
		char ce = (char) test ;
		System.out.println(ce);
		
		int test1 = 99;
		char test2 = (char)test1;
		System.out.println(test2);
		
		long yu = 988888778l;
		char yi = (char) yu;
		System.out.println(yi);
		
		float pr = 99.3f;
		char cp = (char) pr;
		System.out.println(cp);
		
				
	
	}

}

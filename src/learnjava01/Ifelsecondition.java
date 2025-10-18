package learnjava01;

public class Ifelsecondition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		int a = 30;
//		int b = 20;
//		
//		System.out.println(a>b);
//		
//		if(a<b) {
//			System.out.println("hi");
//		}
//		else {
//			System.out.println("hello");
//		}
//	
//	if(true) {
//		System.out.println("selenium");
//		}
//	
//	else {
//		System.out.println("bye"); //dead code
//	}
	
	boolean flag = true ;
	if (flag) {
		System.out.println("cypress");//cy
	}
	
	else {
		System.out.println("bye");
		
	}
	
	int num = 85;
	if (num>=90) {
		
		System.out.println("grade A");
		if (num>=95) {
			System.out.println("elegible for scolorship");
		}
		if (num==100);
		System.out.println("grade A++");
		}
	else {
		System.out.println("you are not eligiable for scholorship");
		if (num<=80);
		System.out.println("grade B");
		if (num<=60) {
			System.out.println("grade C");
			if (num<=30) {
				System.out.println("FAIL!");
			}	
	
	}
	
	else {
		System.out.println("you are eligible for 50% discount ");
	}
	
	
	}
//	String browser ="Chrome";
//
//	if (browser.equals("Chrome")) {
//		System.out.println("Launch Chrome Browser");
//	}
//	if (browser.equals("Firefox")) {
//		System.out.println("Launch Firefox Browser");
//	}
//	if (browser.equals("Edge")) {
//		System.out.println("Launch Edge Browser");
//	}
//	if (browser.equals("Safari")) {
//		System.out.println("Launch Safari Browser");
//	}
//	
//	else {
//		System.out.println("please pass the right Browser...");
//	}

	String browser = "Safari";
	if (browser.equals("Chrome")) {
		System.out.println("Launch Chrome browser");
	}
	else if (browser.equals("Firefox")) {
		System.out.println("Launch Firefox browser");
	}
	else if (browser.equals("Edge")) {
		System.out.println("Launch Edge browser");
	}
	else if (browser.equals("Safari")) {
		System.out.println("Launch Safari browser");
	}
	else {
		System.out.println("Please pass the right browser...");
	}
	System.out.println("-----------------------------------------------");
	//NESTED IF-IF-IF-ELSE -IF-IF-ELSE
	int num1 = 35;
	if (num1>=90){
		System.out.println("Grade A");
		if(num1>=95) {
			System.out.println("Elegible for scholarship");
			if (num1==100);{
			System.out.println("Grade A++");
			}
			}
		else {
			System.out.println("wrong marks");
		}
	}
	if (num1<40) {
		System.out.println("Grade C");
		if (num1>80) {
			System.out.println("You are not eligible for scholorship");
			
		}
		else {
			System.out.println("Fail");
			}
	}
	System.out.println("-----------------");
	String browser1 = "Safari";
	if (browser1.equals("Chrome"))
		{
	System.out.println("Launch chrome browser");}
		else if (browser1.equals("Firefox"))
		{
		System.out.println("Launch Firefox browser");}
		else if (browser1.equals("Edge"))
		{
		System.out.println("Launch Edge browser");}
		else if (browser1.equals("Safari"))
		{
		System.out.println("Launch Safari browser");}
		else {
		System.out.println("please pass the right browser");}
	
	
		int a = 1400;
		int b = 1100;
		int c = 1200;
		int d = 1300;
		
		if (a>b & a>c & a>d) {
			System.out.println(" A is the GOAT ");
		}
		else if (b>a & b>c & b>d) {
			System.out.println(" B is the GOAT ");
		}
		else if (c>a & c>b & c>d) {
			System.out.println(" C is the GOAT ");
			}
		else {
			System.out.println(" D is the GOAT ");
		}
	
	
	
	
	}
	
	
}

	

		
	
	
	
	
	
	
	

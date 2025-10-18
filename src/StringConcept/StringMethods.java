package StringConcept;

import java.util.Arrays;

public class StringMethods {

	public static void main(String[] args) {
		
		String str = "hello hi this is my java code and i am so happy"; //here lowest index is h and the higgest is y
		System.out.println(str.length());
		System.out.println(str.charAt(1));
//		System.out.println(str.charAt(41)); StringIndexOutOfBoundException
//		System.out.println(str.charAt(-1));  StringIndexOutOfBoundException
		System.out.println(str.indexOf("h"));
		System.out.println(str.indexOf("i")); // 1st occurance of i 
		System.out.println(str.indexOf("i", 2)); // 2nd occurance of i (this is not working if we added hello 
		
		System.out.println(str.indexOf("i",str.indexOf('i')+1)); //2nd occurance
		
		System.out.println(str.indexOf("i",str.indexOf('i')+1)+1); //3rd occurance 
		
		String mesg = "welcome admin";  //can be used for validation purpose 
		if (mesg.indexOf("admin") ==8) {
			System.out.println("PASS");
		}
		else {
			System.out.println("FAIL");
		}
		
		//Contains
		String q1 = "I love java" ;
		if (q1.contains("java")) {
			System.out.println("PASS");
		}
		else {
			System.out.println("FAIL");
		}
		System.out.println("__________________");
		String url = "https://www.myntra.com/myntra-fashion-store?f=Brand%3AU.S.%20Polo%20Assn.%2CU.S.%20Polo%20Assn.% ";
		
		if (url.indexOf("https") == 0) {
		System.out.println("PASS");	
		}
		
		
		//TRIM 
		String test = "   hello testing  " ;
		System.out.println(test.trim());
		
		//REPLACE 
		String rest = "hello selenium";
		System.out.println(rest.replace(" ", ""));
		
		String date = "15/06/2025";  //replace "/ " with "-"
		System.out.println(date.replace("/", "-"));
		
		//lower case and upper case 
		
		String pop = "I love java programming" ; // as per immutable concept below code will create new string 
		System.out.println(pop.toUpperCase());
		
		String pop1 = "I love java programming " ; // as per immutable concept below code will create new string 
		System.out.println(pop1.toLowerCase()); //in this case one more string will be created in the pool 
		
		//starts with and ends with 
		
		System.out.println(pop.startsWith("I love"));
		System.out.println(pop.endsWith("programming"));
		
		//equals 
		String m1 = "Hello Selenium " ;
		String m2 = "hello SElenium " ;
		
		System.out.println(m1.equals(m2)); //false
		System.out.println(m1.equalsIgnoreCase(m2)); // true
		
		//Split
		
		String lang = "Java_python_JavaScript_Ruby";
		String w1 [] = lang.split("_");
		
		System.out.println(w1[1]); //place of the value 1
		System.out.println(Arrays.toString(w1));
		
		System.out.println("__________________________");
		
		String top = "xXhelloXxXSeleniumxxXXXtestingXxXAutomation ";
		String y1 [] = top.split("xX");
		
		System.out.println(y1[0]); //answer is nothing 
		System.out.println(Arrays.toString (y1)); //print all 
		
		//just to proof that there is nothing print on the code above below code is run : 
		System.out.println(y1[0].length());
		
		System.out.println("_________________________");
		
		//ESCAPE
		
		String data = "Pooja;Sharma;Banglore;IBM;SDET;QA" ;
		String h1[]=  data.split(";") ;
		System.out.println(Arrays.toString(h1)); //print all post splitting on the basis ";"
		
		System.out.println("++++++++++++++++++++");
		String domin = "Aliana.Sharma.Banglore.IBM.SDET.QA" ; //try escaping the line using "."
		String dom [] = domin.split("\\.");
		System.out.println(dom[0]);
//		System.out.println(Arrays.toString(dom));
		
		System.out.println("{{{{{{{{{{{{{{{{{{{{{{{{{{{{");
		
		String do2= "Shushmita||Sharma||Banglore||IBM||SDET||QA" ; //try splitting the line using "||"
		String do3 [] = do2.split("\\|\\|");
		System.out.println(do3[0]);
		
		System.out.println("**********");
		
		String exp = "karishma&&Sharma&&Banglore&&IBM&&SDET&&QA" ; //try splitting the line using "&"
		String expt [] = exp.split("&&");
		System.out.println(expt[0]);
		
		String message = "I love \"Java\" Programming " ;
		System.out.println(message);
		
		//Substring 
		String trmeseg = "is your order id is 12345" ;
		System.out.println(trmeseg.substring(3)); //to begin from 3rd character 
		System.out.println(trmeseg.substring(0, 6));
		System.out.println(trmeseg.substring(trmeseg.indexOf("id"))); // display from character mentioned in quotes""
		System.out.println(trmeseg.substring(trmeseg.indexOf("id")+3,trmeseg.length())); //display from "" till the end of the line
		System.out.println(trmeseg.indexOf("i", 3));
		
		

		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}

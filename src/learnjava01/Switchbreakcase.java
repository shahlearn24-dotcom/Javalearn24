package learnjava01;

public class Switchbreakcase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		String browser = "  Chrome ";
//		switch (browser.toLowerCase().trim()) {
//		case "chrome":
//			System.out.println("Launch chrome");
//			break;
//		case "firefox":
//			System.out.println("Launch firefox");
//			break;
//		case "edge":
//			System.out.println("Launch edge");
//			break;
//		case "safari":
//			System.out.println("Launch safari");
//			break;
//
//		default:
//			System.out.println("Please pass the right browser...");
//			break;
//		case "brave":
//			System.out.println("Launch brave");
//			break;
//			
//		}
		
		System.out.println("--------------");
		//use cases for Switch break 
		// Cross Browser logic 
		// Cross OS logic - WIN / MAC / LINUX 
		// MULTI ENVIRONMENT ; QA / DEV / STAGE / UAT / PROD 
		// RBAC : USER PERMISSIONS : User , Admin , Seller , Partner , Vendor , Distributer 
		// Payment Methods : UPI , PAYPAL , CC , DEBIT , Netbanking 
		// OLA ,UBER -BOOKING TYPE : Single ,Multiple 
		
		

		System.out.println("------------");
		// switch does not allows boolean,long,float and double
		// allowed byte,short,char and int
		int days = 1;
		switch (days) {
		case 1:
			System.out.println("Monday");
			break;
		case 2:
			System.out.println("Tuesday");
			break;
			case 3:
			System.out.println("Wednesday");
			break;
			case 4:
			System.out.println("Thursday");
			break;
			case 5:
			System.out.println("Friday");
			break;
			case 6:
			System.out.println("Saturday");
			break;
			case 7:
			System.out.println("Sunday");
			break;
		
		default:
			System.out.println("Please pass the right day number");
			break;
		}
		// NOTE : WE CAN CONVERT ENY DATA TYPE TO STRING 
		//convert char to string --(topic)
		//char contains ASCII values 
		
		
		char ch = 'I'; 
		String alpha = String.valueOf(ch); // here the char 'A' converted to "A" (single quote to double quote)
		switch (alpha.toLowerCase()) {   // here using {.tolowercase } convert A to a
		case "a": //WE WILL HAVE TO SWITCH THE VALUE OF ( ' ) TO ( " ) in each case
			System.out.println(ch+" is a vowel"); 
			break;
		case "e":
			System.out.println(ch+" is a vowel");
			break;
		case "i":
			System.out.println(ch+" is a vowel");
			break;
		case "o":
			System.out.println(ch+" is a vowel");
			break;
		case "u":
			System.out.println(ch+" is a vowel");
			break;

		default:
			System.out.println(ch+ " is a consonent");
			break;
		}
		
		
		// assignment --
		int ak = 97;
		switch (ak) {
		case 'a' :
			System.out.println("Bhaudya");
			
			break;

		default:
			break;
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}

package FunctionsConcept;

public class Browser {

	//Acceptance criteria : write a function
	//name :launchBrowser
	//input param : String browserName
	//logic : launch the browser 
	//return : boolean
	//if browser is not found : return false 
	
	public boolean lunchMyBrowser (String browsernName) { //browserName is the parameter
		System.out.println("trying to launch browser1 : "+ browsernName);
		boolean isLaunched = true;
		
		switch (browsernName.toLowerCase().trim()) {
		case "chrome":
			System.out.println("chrome is launched ");
			break;
		case "firefox":
			System.out.println("firefox is launched ");
			break;
		case "edge":
			System.out.println("edge is launched ");
			break;
		case "safari":
			System.out.println("safari is launched ");
			break;

		default: 
			System.out.println("browser is not found please pass the right browser...");
			return false ;
		}
		return isLaunched ;
	}
	
	public boolean lunchBrowser (String browserName) { //browserName is the parameter
		System.out.println("trying to launch browser : "+ browserName);
		
		switch (browserName.toLowerCase().trim()) {
		case "chrome":
			System.out.println("chrome is launched ");
			return true ;
		case "firefox":
			System.out.println("firefox is launched ");
			return true ;
		case "edge":
			System.out.println("edge is launched ");
			return true ;
		case "safari":
			System.out.println("safari is launched ");
			return true ;

		default: 
			System.out.println("browser is not found please pass the right browser...");
			return false ;
		}
	}
	

	public static void main(String[] args) {
		Browser obj = new Browser();
		boolean flag = obj.lunchBrowser("chrome"); //pass the argument
		System.out.println(flag);
		if (flag) {
			System.out.println("enter the app url ...");
		}
		System.out.println("----------------");
		
		boolean isLaunched = obj.lunchMyBrowser ("firefox");
		System.out.println(isLaunched);
		if (isLaunched) {
			System.out.println("enter the app url");
		}
		
		
	}

}

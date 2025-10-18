package MethodCalling;

public class employee {

	public void sendMail () {  //if method is non static then a1.sendMail (object ref name.funtion name)
		System.out.println("send email method ");
	}
	public static void getMail (employee a2) {  //if method is static in nature then employee.getMail (class.function)
		System.out.println("get email method ");
		a2.sendMail();
	}
	
	
	public static void main(String[] args) {
		
		employee a1 = new employee() ;
		employee.getMail(a1); 
		
	}

}

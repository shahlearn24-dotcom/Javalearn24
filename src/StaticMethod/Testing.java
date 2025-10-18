package StaticMethod;

public class Testing {
	//static method can be overloaded 

	public static void sendMail () {
		System.out.println("send mail");
	}
	public static void sendMail (String subject ) {
		System.out.println("send mail" + subject);
	}
	public static void sendMail (String subject ,String to) {
		System.out.println("send mail" + subject + " " + to);
	}
	public static void sendMail (String subject ,String to , String cc) {
		System.out.println("send mail" + subject + " " + to +" " + cc);
	}
	
	
	
	
	
	
	
	
	public static void main(String[] args) {
		Testing.sendMail();
	}

}

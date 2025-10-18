package ClassConcept;

public class User {
	
		String name ;
		int age;
		String city ;

	public static void main(String[] args) {
		
		User u1 = new User ();
		u1.name = "Rashmi";
		u1.age = 35;
		u1.city = "Delhi";
		
		User u2 = new User ();
		u2.name = "Amol";
		u2.age = 35;
		u2.city = "Kolhapur";
		
		User u3 = new User ();
		u3.name = "Lavanya";
		u3.age = 35;
		u3.city = "Hyderabad";
		
		System.out.println(u1.name+" "+u1.age+" "+u1.city);
		System.out.println(u2.name+" "+u2.age+" "+u2.city);
		System.out.println(u3.name+" "+u3.age+" "+u3.city);
		
		System.out.println("____________________________");
		
		u1=u2;
		System.out.println(u1.name+" "+u1.age+" "+u1.city);
		System.out.println(u2.name+" "+u2.age+" "+u2.city);
		System.out.println(u3.name+" "+u3.age+" "+u3.city);
		
		System.out.println("________________________");
		
		
//		new User(); // a example of anti-design pattern 
//		new User().name="Peter";
//		new User().age= 90;
//		
//		System.out.println(new User().age);
		
		
		User u4 = new User ();
		u4.name = "Bannu";
		u4.age = 35;
		u4.city = "Gurugram";
		
		
		User u5 = new User ();
		u5.name = "Chaitanya";
		u5.age = 28;
		u5.city = "Ranikhet";
		
		
		User u6 = new User ();
		u6.name = "Danish";
		u6.age = 31;
		u6.city = "Pali";
		
		
		User u7 = new User ();
		u7.name = "Fahad";
		u7.age = 35;
		u7.city = "West Bengal";
		
		u4 = u6;
		u5 = u7;
		u6 = u4;
		
		System.out.println("------------------------------");
		
		System.out.println(u4.name+" "+u4.age+" "+u4.city); //answer was correct *
		System.out.println(u5.name+" "+u5.age+" "+u5.city);
		System.out.println(u6.name+" "+u6.age+" "+u6.city);
		System.out.println(u7.name+" "+u7.age+" "+u7.city);
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}

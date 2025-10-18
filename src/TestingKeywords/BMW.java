package TestingKeywords;


public class BMW extends Car{
	int speed = 200 ;
	String parking = "BMW AutoPark";
	
	public void getFinalSpeed () {
		int carSpeed = super.speed;
		System.out.println("car speed --> "+ carSpeed );
		String park = super.parking; //here parking is the parent class variable
		System.out.println("parking = "+park);
		System.out.println(speed);
	}
	@Override
	public void start () {
		super.start(); //WITHOUT SUPER KEYWORD I CANNOT USE PARENT CLASS METHOD 
		System.out.println("BMW -- start ");
	}
	
		public void display () {
			System.out.println(super.speed);
			System.out.println(speed);
			super.start();
			stop();
			
			
		}
		
		
		
	
}

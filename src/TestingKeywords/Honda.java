package TestingKeywords;

public class Honda extends Car1{
	
	int speed = 200 ;
	
	public Honda() {
		super();
		System.out.println("Child Default Const");
	}
	public Honda(int q ) {
		super();
		System.out.println("Param Child constructor");
	}
	
	
	public void getFinalSpeed (){
		int carSpeed = super.speed ;
		System.out.println("@@@@@@@@@@@@@@@@");
		System.out.println(carSpeed); //100
//		super.start();
	}
	@Override
	public void start () {
		System.out.println("-----Honda START--------");
	}
	
	public void display () {
		System.out.println("--------------------");
		System.out.println(speed);	
	int s1 = super.speed;
	System.out.println(s1);
	

	}
	

	}
	
	


package Abstract;

//we cannot create the object of the abstract class 
	


	public abstract class Page {
	//abstract + non abstract methods
	
		public Page () {
		System.out.println("page default constructor");
		}
		public Page (int a) {
			System.out.println("one param page constructor" + " "+a );
		}
		public Page (int a, int b) {
			System.out.println("two param page constructor"+ ""+a+ " "+b );
		}
	
	public abstract void title ();
	public abstract void url ();
	
	int price = 10;
	
	public final void displayLogo () {
		System.out.println("page--logo");
	}
	public void displayLoadingTime() {
		System.out.println("page--displayLoadingTime --10 secs");
	}
	
	
	public static void footers () {
		System.out.println("page--footers");
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}

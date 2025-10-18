package Abstract;

public class Login extends Page {
	
	int price = 50;
	
	public Login () {
		System.out.println("LP -- constructor");
	}
	public Login (int a) {
		System.out.println("LP -- constructor" +" "+ a);
	}
	public Login (int a, int b) {
		System.out.println("LP -- constructor" +" "+ a+" "+b);
	}
	@Override
	public void title() {
		System.out.println("LP- title");
	}

	@Override
	public void url() {
		System.out.println("LP--url");
	}
	
	@Override
	public void displayLoadingTime() {
		System.out.println("page--displayLoadingTime --5 secs");
	}
	
	public void doLogin (String un,String pwd ) {
		System.out.println("enter username "+un );
		System.out.println("enter username "+pwd);
		System.out.println("click on login button ");
		System.out.println("user is logged in ");
	}

}

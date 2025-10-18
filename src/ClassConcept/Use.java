package ClassConcept;

public class Use {
	
	public void test (){
		System.out.println("Print name - ");}
	
	public String test1 (){
		System.out.println("Get your trainer name- ");
		String name ="Bhaudya";
		return name;
	}
		
	public int getmarks () {
	int a= 10;
	int b = 20;
	int c = 30;
	int finalmarks = a+b+c;
	return finalmarks ;
	}
	
	public boolean isElementExist() {
		System.out.println("checking if element avaliable.. ");
		return false ;
	}
	//examples with some input and some return 
	public int add (int a, int b) {//a and b are parameters
		System.out.println("adding two int numbers");
		int sum = a+b ;
		return sum;
	}
	
	

	
	public int getStudentMarks (String studentName) {
		System.out.println("Getting student marks - " + studentName);
	int marks = -1;
	if (studentName.equals("Lasith Malinga")) {
		int score = 60 ;
		int negativemark = -5 ;
		marks = score + negativemark;
	}
	else if (studentName.equals("Tom Cruse ")) {
		int score = 70 ;
		int negativemark = -2 ;
		marks = score + negativemark;
	}
	else if (studentName.equals("Charlin Chaplin")) {
		int score = 90 ;
		int negativemark = -5 ;
		marks = score + negativemark;}
		
	else if (studentName.equals("Grump Game")) {
			int score = 100 ;
			int negativemark = -25 ;
			marks = score + negativemark; 
	}
	else {
		System.out.println("No records found for - "+ studentName);
	}
		return marks ;
	}
	
	public static void main(String[] args) { //main method is the caller method 
		System.out.println("Test main method");
		Use a1 = new Use();
		a1.test();
		String q=a1.test1();
		System.out.println(q);
		if (q.equals("Bhaudya")) {
			System.out.println("lets open NAL");
		}
		System.out.println(a1.test1());
		System.out.println("____________");
		int w1= a1.getmarks();
		System.out.println(w1);//1
		System.out.println(a1.getmarks());//2
		System.out.println("++++++++++++++++");
		boolean e1= a1.isElementExist();
		if (e1) {
			System.out.println("click on it ");
		}
		else {
			System.out.println("element not found ");
		}
		
		System.out.println(a1.isElementExist());
		int f1= a1.add(20, 30) ; //20 30 are the arguments /values : is also called call by value 
		System.out.println(f1);
		int g1 = a1.add(100, 90) ;
		System.out.println(g1);
		int h1 =a1.add(-1, -1);
		System.out.println(h1);
		int j1=a1.add(70, -20);
		System.out.println(j1);
		
		System.out.println("=======================");
		
		int l1 = a1.getStudentMarks("Game");
		System.out.println(l1);
		if (l1>=0 ) {
			System.out.println("Print the marksheet ");
		}
		
		
		
	}

}
	

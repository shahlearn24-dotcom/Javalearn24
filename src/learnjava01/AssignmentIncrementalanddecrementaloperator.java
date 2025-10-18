package learnjava01;

public class AssignmentIncrementalanddecrementaloperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i = 11;
		int j = i++ + ++i;
		
		System.out.println(i); //13
		System.out.println(j); //24
		
		int a = 11;
		int b = 22;
				
		int c = a+b+a++ + b++ + ++a + ++b;
		
		System.out.println(a);//13
		System.out.println(b); //24
		System.out.println(c); //103
		
		int i1 = 0;
		int j1 = i++ - --i + ++i - i--;
		
		System.out.println(i1);//0
		System.out.println(j1);//0 -solved wrong
		
			
		
		
		
		
		
	}

}

package learnjava01;

public class CharConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//ASCII : characters value : universal
		//a-z : 97 to 122
		//A-Z : 65 to 90
		//0-9 : 48 to 57
		
		char ch = 'a';
		char bh = 'b';
		
		System.out.println(ch+bh); //195
		
		System.out.println('a');//a
		System.out.println(ch-bh); //97-98 = -1
		
		System.out.println(ch/2);//48
		System.out.println(ch/2.0); //48.5
		
		System.out.println('a'+'A'); //97+65=162
		System.out.println('$'+'a'); // ' ' inside the single brackets only one digit we can write
		
		System.out.println(' '+1);
		System.out.println("hello"+"world"+ch+bh);
		System.out.println("hello"+"world"+(ch+bh));
		
		char th = 'g';
		System.out.println(th+0);// to know the value of g 
		
		char yh = 'a';
		System.out.println((byte)yh); //97
		
		char rh = 'a';
		char ph = 'b';
		int er = 100;
		System.out.println(rh+ph+er); //value will give total inchuding ascii values
		
		System.out.println((char)97);
		System.out.println((char)45);
		System.out.println((char)32); //getting the ' '(space)
		System.out.println('-'+0); //finding the value by adding 0 or using (char) 
		
		
		

	}

}

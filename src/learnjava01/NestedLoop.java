package learnjava01;

public class NestedLoop {

	public static void main(String[] args) {
		
//		00 01 02 03 04 05
//		10 11 12 13 14 15
//		20 21 22 23 24 25
//		30 31 32 33 34 35
//		40 41 42 43 44 45
//		50 51 52 53 54 55
		
		//Use cases ;
		// read data from excel sheet/ csv 
		// iterate 2d array 
		
		for (int i=0; i<=5; i++ ) {
		for (int j=0; j<=5; j++ ) {
		System.out.print(i+""+j+" ");		
			}
		System.out.println();
		}
		
		for (int a=0; a<=5; a++) {
		for (int b=0; b<=5; b++) {
		for (int c=0; c<=5; c++) {
			System.out.print(a+""+b+""+c+" ");
		}
		System.out.println();
		}
		}
		System.out.println("{{{{{{{{{{{{{{{{{{{{{{{{{{{{{{{{{{{{{{");
		
		for (int e=0; e<=5; e++) {
		for (int f=0; f<=5; f++) {
		for (int g=0; g<=5; g++) {
		for (int h=0; h<=5; h++) {
			System.out.print(e+""+f+""+g+""+h+" ");
		}
		  System.out.println();
		}
		}
		}
		
		
		
		
		
		
		
		
		

	}

}

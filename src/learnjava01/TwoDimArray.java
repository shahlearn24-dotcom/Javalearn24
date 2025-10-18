package learnjava01;

public class TwoDimArray {

	public static void main(String[] args) {
		String data [] []= {
		{"Mackbook ","Mackbook Pro ","Apple"," In Stock "},
		{"Imack","IMACK","APPLE","In Stock"} ,
		{"Samsung","Samsung Monitor", "Samsung ", "Out of Stock "},
		{"Canon","DSLR Camera","Canon", "In Stock "},
		};
		System.out.println(data.length);
		System.out.println(data[0][1]);
		System.out.println(data[3][1]);
		
		for (int i =0 ; i<=3; i++) { //nested for loop 
		for (int j=0 ; j<=3; j++ ) {
			System.out.print(data [i][j]);
		}
		System.out.println();
		}
		
		System.out.println("^^^^^^^^^^^^^^^^^^^^^^^^^^^^");
		//chatgpt -- (for each loop )
		for (String[] row : data) {  // Iterating over each row (which is a String array)
		    for (String item : row) {  // Iterating over each String in the row
		        System.out.print(item + " | "); // Printing each item with a separator
		    }
		    System.out.println(); // Moves to the next line after printing a row
		}


	
//		for (int i=0; i<=3; i++ ) {
//			for(int j=0; j<=3 ; j++ ) {
//				System.out.print(data [i][j]);
//			}
//			System.out.println();
//		}
		System.out.println("+++++++++++++++++++++++");
		
		
		
		
		
		
		}
		
	}



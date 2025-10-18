package FunctionsConcept;

import java.util.ArrayList;
import java.util.Arrays;

public class Customer {
	
	public ArrayList <String> getProductList (String name) {
		System.out.println("getting the product list of the customer - "+ name);
		
		ArrayList <String> productlist = new ArrayList <String> ();
		
		if (name.equals("ramya")) {
			productlist.add("imac");
			productlist.add("mackbook pro");
			productlist.add("ipad");
		}
		else if (name.equals("sweta")) {
			productlist.add("samsung galaxy");
			productlist.add("samsung tablet");
	}
		else if (name.equals("abhi")) {
			productlist.add("samsung galaxy");
		}
		else { System.out.println("customer not found...");
			}
		return productlist ;
		}
	
	public String[] gotproductList () {
		String product []= {"mackbook","imac","sim","ipad","iodex"} ;
		return product ;
	}
	
	public String[] bikeName() {
		String models []= {"Kawasaki Z900","Pulsar 220","Honda Shine","","Aprila 457"} ;
		return models ;
	}
	public String [] booksName () {
		String goodBooks [] = {"Norwedian Wood" ,"1Q18 ", "Name Of the Wind ","Wings Of fire"} ;
		return goodBooks ;
	}
	public int [] Fdrequest () {
		int tellAmount [] = {98000,87000,96000,99000,88000,99500} ;
		return tellAmount ;
	}
	public boolean [] permatent () {
		boolean isThere [] = {true,false,false,true,false,true} ;
		return isThere ;
	}	

	public static void main(String[] args) {
		Customer a1 = new Customer();
		ArrayList<String> prlist = a1.getProductList ("sweta");
		System.out.println(prlist);
		System.out.println(prlist.size());
		
		System.out.println("_______________________");
		String pr [] = a1.gotproductList ();
		System.out.println(pr.length);
		System.out.println(Arrays.toString(pr));
		String s1 [] = a1.bikeName();
		System.out.println(Arrays.toString(s1));
		String e1 [] = a1.booksName();
		System.out.println(Arrays.toString(e1));
		int y1 []= a1.Fdrequest();
		System.out.println(Arrays.toString(y1));
		boolean u1 [] = a1.permatent ();
		System.out.println(Arrays.toString(u1));
		ArrayList<String> i1= a1.getProductList("ramya") ;
		System.out.println(i1); 
		
	}

}

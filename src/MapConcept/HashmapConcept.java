package MapConcept;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class HashmapConcept {
	

	
	public static void main(String[] args) {
		//Key-Value pair : Hashmap
		// Hashmap is class 
		// It does not maintains the order : No Index
		// Name : Mackbook 
		 //Brand : Apple
		// Stock : In Stock 
		// Price : 1000 
		// Available : true 
		
		HashMap<String ,Object > datamap = new HashMap<String ,Object >();
		
		datamap.put("Name", "Mackbook");
		datamap.put("Brand", "Apple");
		datamap.put("Stock", "Instock");
		datamap.put("Price", 1000);
		datamap.put("Avaliable", true);
		
		System.out.println(datamap);
		
		String v1 = (String ) datamap.get("Name");
		System.out.println(v1);
		
		String p1 = (String ) datamap.get("Brand");
		System.out.println(p1);
		String p2 = (String ) datamap.get("Stock");
		System.out.println(p2);
		int p3 = (Integer) datamap.get("Price") ;
		System.out.println(p3);
		boolean p4 = (Boolean ) datamap.get("Avaliable");
		System.out.println(p4);
		
		//only one null key is allowed but n no of null values are allowed 
		//null key will go on the 1st position 
		HashMap <String ,Integer > studentMap = new HashMap <String ,Integer > ();
		studentMap.put("Tom", 90) ;
		studentMap.put("Peter", 40) ;
		studentMap.put("Ravi", 50) ;
		studentMap.put("Ravi", 70) ; //latest value of ravi will be printed 
		studentMap.put("Pooja", 60) ;
		studentMap.put(null, 45) ;
		
		System.out.println(studentMap);
		
		System.out.println(studentMap.get("Tom"));
		System.out.println(studentMap.get("Peter"));
		System.out.println(studentMap.get("Ravi"));
		System.out.println(studentMap.get("Pooja"));
		System.out.println(studentMap.get("Naveen"));
		System.out.println(studentMap.get(null));
		
		HashMap <String , String > Empdata = new HashMap <String , String > ();
		Empdata.put("Naveen", "QA");
		Empdata.put("Sonali", "Dev");
		Empdata.put("Shweta", "Admin");
		
		HashMap <String , Integer> userMap = new HashMap <String , Integer> ();
		userMap.put("Tom", 100) ;
		userMap.put("Sonali", 200) ;
		userMap.put("Ravi", 300) ;
		userMap.put("Shweta", 400) ;
		userMap.put(null, 500) ;
		System.out.println("++++++++++++++++++");
		
		// LinkedHashMap will maintain the serial for get method 
		LinkedHashMap <String , Integer> userMap1 = new LinkedHashMap <String , Integer> ();
		userMap1.put("Tom", 250) ;
		userMap1.put("Sonali", 350) ;
		userMap1.put("Ravi", 450) ;
		userMap1.put("Shweta", 550) ;
		userMap1.put(null, 650) ;
		
		System.out.println(userMap1);
		
		Map<String , String > best = new HashMap <String, String> ();
		best.put("Naveen", "QA");
		System.out.println(best);
		
		
		
		
		
		
	}

}

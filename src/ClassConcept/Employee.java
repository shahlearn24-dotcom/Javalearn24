package ClassConcept;

public class Employee {  //Create class variables post class (NOT IN MAIN METHOD )

	//class properties / variables / templete /blueprint 
	String name ;
	String designation ;
	int id ;
	String dept;
	boolean isPermanent ;
	
	
	public static void main(String[] args) {
		//a)always create the object with the reference name and use the reference name to access 
		// a) the property (dont use the anti-patterns .)
		//class is -Blueprint,template ,category for all the objects 
		//Human - name ,age ,height 
		//Laptop -name ,brand ,colour ,RAM 
		//Employee -name ,designation ,city ,dept ,manager 
		
		//System.gc(); //calling the garbage collector programatically .
		//(GC is totally dependent on JVM to be called hence there is no guarentee that it will 
		// be called .)
		
		//Heap memory is also called as Object .
		// And object will always be created in the heap memory .
		
		
		//Create the object : using new keyword**
		Employee obj = new Employee();
		
		//Employee is the "Class" -(Class are non-primitive )
		//obj is the "object reference variable "
		//object is the "new Employee(); " post "=" all is object 
		
		System.out.println(obj.name);
		System.out.println(obj.id);
		System.out.println(obj.isPermanent);
		
		obj.name="Tom";
		obj.designation="Manager";
		obj.id=100;
		obj.dept="Admin";
		obj.isPermanent=true;
		
		System.out.println("_________________");
		
		System.out.println(obj.name);
		System.out.println(obj.id);
		System.out.println(obj.dept);
		System.out.println(obj. designation);
		System.out.println(obj.isPermanent);
		
		
		System.out.println("_______________________");
		
		Employee e1 = new Employee();
		e1.name="Truce";
		e1.designation="Supervisor";
		e1.id=159;
		e1.dept="Ops";
		e1.isPermanent=true;
		
		System.out.println(e1.name); //
		System.out.println(e1.id);
		System.out.println(e1.dept);
		System.out.println(e1. designation);
		System.out.println(e1.isPermanent);
		
		System.out.println("__________________________");
		
		Employee d = new Employee ();
		d.name ="Mice";
		d.designation = "Assist Manager";
		d.id = 161;
		d.dept = "Ops";
		d.isPermanent= true;
		
		System.out.println(d.name); //
		System.out.println(d.id);
		System.out.println(d.dept);
		System.out.println(d. designation);
		System.out.println(d.isPermanent);
		System.out.println("_________________________");
		
//		
//		Employee e2 = new Employee ();
//		e2=null ;
//		
//		e2.name ="Abhi";//NPE (null point exception)
//		System.out.println(e2.name);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}

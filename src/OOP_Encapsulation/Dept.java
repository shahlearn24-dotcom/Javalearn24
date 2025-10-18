package OOP_Encapsulation;

public class Dept {

	public static void main(String[] args) {

		Employee e1 = new Employee("Cruze", 12, 15.57, true);
		System.out.println(e1.getName()+" "+e1.getAge()+" "+e1.isActive()+" "+e1.getSalary()) ;
		e1.setAge(19) ;
		System.out.println(e1.getName()+" "+e1.getAge()+" "+e1.isActive()+" "+e1.getSalary()) ;
		e1.setName("Xaomi");
		System.out.println(e1.getName()+" "+e1.getAge()+" "+e1.isActive()+" "+e1.getSalary()) ;
		
//		e1.setName("Cruze");
//		e1.setSalary(13.22);
//		e1.setActive(true);
//		e1.setAge(15);
		
		
		
		
		
		
		
		
		
		
	}

}

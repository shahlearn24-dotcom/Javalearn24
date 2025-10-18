package OOP_Encapsulation;


public class dep1 {

	public static void main(String[] args) {
		
		empl1 q1 = new empl1 ();
		q1.setAge(47);
		q1.setisActive(true);
		q1.setName("Jack");
		q1.setSalary(16.77);
		System.out.println(q1.getAge()+" "+q1.getName()+" "+q1.getSalary()+" "+q1.getisActive());
	}

}

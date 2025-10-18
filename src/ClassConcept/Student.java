package ClassConcept;

public class Student {

	public static void main(String[] args) {
		Student s1 = new Student (); 
		int m1 = s1.getStudentMarks("vaibhav");  //vaibhav is the argument here
		System.out.println(m1);
		if(m1>0) {
			System.out.println("Print the marksheet");
		}
	}
	//Acceptance criteria :
	//Write a function :were we have to get the student marks on the basis of student name 
	//Function name : getStudentMarks(String studentName )
	//return: marks (int)  
	
	public int getStudentMarks (String studentName) {  //here studentName is the parameter
		System.out.println("Getting Students Marks "+"-"+ studentName );
		int marks = -1;
		if(studentName.equals("vaibhav")) {
			int score =90;
			int negativeMarks= -5;
			marks = score + negativeMarks;
			}
		else if(studentName.equals("parul")) {
			int score =2;
			int negativeMarks= -2;
			marks = score + negativeMarks;
		}
		else if (studentName.equals("abhishek")) {
			int score =70;
			int negativeMarks= -10;
			marks = score + negativeMarks;
	}
		else { System.out.println("student not found .." + studentName);
			}
		return marks;
		}
}

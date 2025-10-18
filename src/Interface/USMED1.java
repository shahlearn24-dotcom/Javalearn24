package Interface;

public interface USMED1 {
	
	int A = 12 ; //can be called via child class 
	
	public static void printbillk() {
		System.out.println("USMED1 -- printbillk");
	}
	default void ch () {
		System.out.println("USMED1--default ");
	}
	default void ch1 () {
		System.out.println("USMED1 __ch1 ");
	}
	
	public void physioMed ();
	public void oncologyMed ();
	public void dentalMed();
	public void emergencySer();

}

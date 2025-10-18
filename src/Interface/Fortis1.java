package Interface;

public class Fortis1 implements USMED1 ,UKMed1 {
	
//	static final int A = 13;
	
	public static void printbillk() {  //method hiding 
		System.out.println("Fortis1-- printbillk");
	}
	public void q1 () {
		System.out.println("Fortis1 ---- non static method ");
	}
	@Override
	public void physioMed() {
		System.out.println("Fortis1 -us- physioMed");
	}
	@Override
	public void oncologyMed() {
		System.out.println("Fortis1 -us- oncologyMed");
		
	}
	@Override
	public void dentalMed() {
		System.out.println("Fortis1 +us+ dentalMed");
	}
	@Override
	public void emergencySer() {
		System.out.println("Fortis1 +us+ emergencySer");
	}
	@Override
	public void orthoSer1() {
		System.out.println("Fortis1 #uk# orthoSer1");
	}
	@Override
	public void pediaSer1() {
		System.out.println("Fortis1 #uk# pediaSer1");
	}
	@Override
	public void neuroSer1() {
		System.out.println("Fortis1 #uk# neuroSer1");
	}
	@Override
	public void emergencySer1() {
		System.out.println("Fortis1 #uk# emergencySer1");
	}
	

	
	
	
	
	
	

//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//
//	}

}

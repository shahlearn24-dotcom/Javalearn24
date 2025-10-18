package Interface;

public class Test1 {

	public static void main(String[] args) {
		Fortis1 fh = new Fortis1 ();
		USMED1.printbillk();
		USMED1.printbillk();
		Fortis1.printbillk();
		fh.q1();
		
		System.out.println("______________");
		
		fh.ch();
		fh.ch1();
		
		System.out.println("______________");
		System.out.println(USMED1.A);
		System.out.println(Fortis1.A);
		
		System.out.println("****top casting via interface-class");
		USMED1 e1 = new Fortis1();
		e1.ch();
		e1.ch1();
		e1.dentalMed();
		e1.emergencySer();
		e1.oncologyMed();
		e1.physioMed();
		System.out.println("%%%%%%%%%%% ");
		
		UKMed1 r1 = new Fortis1();
		r1.emergencySer1();
		r1.neuroSer1();
		r1.orthoSer1();
		r1.pediaSer1();
		
		
		
		System.out.println("*****TOP CASTING INTERFACE TO INTERFACE ******");
		
		UKMed1 r2 = (UKMed1) e1 ;
		r2.emergencySer1();
		r2.neuroSer1();
		r2.orthoSer1();
		r2.pediaSer1();
		
		USMED1 e2 = (USMED1) r1 ;
		e2.ch();
		e2.ch1();
		e2.dentalMed();
		e2.emergencySer();
		e2.oncologyMed();
		e2.physioMed();
		
		
		
		
		
	}

}

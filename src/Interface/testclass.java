package Interface;

public class testclass {

	public static void main(String[] args) {
		
		FortisHospital fh = new FortisHospital ();		
		fh.physioServices();
		fh.cardioServices();
		fh.dentalServices();
		fh.emergencyServices();
		fh.entServices();
		fh.medicaltraining();
		fh.neuroServices();
		fh.oncology();
		fh.optServices();
		fh.covidVaccination();
		fh.medicalRnD(); //overridden 
		System.out.println("________________________");
		System.out.println(USmedical.MIN_FEE);
		System.out.println(FortisHospital.MIN_FEE);
		fh.medicalRecords();
		
		USmedical.printbilling();
		FortisHospital.printbilling();
		Medicalclass.medicalNews();
		fh.medicalRecords(); //default method from parent interface 
		
		System.out.println("________________________");
		rainbowHospital y1 = new rainbowHospital () ;
		y1.covidVaccination(); // override 
		y1.Hypertension(); // individual 
		y1.neuroServices();
		
//		USmedical q1 = new USmedical (); cannot instantiate error 
		
		
	}

}

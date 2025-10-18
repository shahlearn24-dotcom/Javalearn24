package Interface;

public class FortisHospital extends Medicalclass implements USmedical , UKMedical, IndiaMedical {
	
	
	
	static final int MIN_FEE = 100 ; //there is no concept of variable overriding this is fortisHospital own variable
	
	// method hiding -
	public static void printbilling () {
		System.out.println("FH--- BILLING");
	}
	@Override
	public void medicalRecords () {
		System.out.println("FH medical records");
	}
	//US
	@Override
	public void physioServices() {
		System.out.println("FH -- physioServices");
	}

	@Override
	public void oncology() {
		System.out.println("FH -- oncology ");
	}

	@Override
	public void dentalServices() {
		System.out.println(" FH --dentalServices ");
		
	}
	
	//UK
	@Override
	public void orthoServices() {
		System.out.println(" FH --orthoServices ");
	}

	@Override
	public void pediaServices() {
		System.out.println(" FH --pediaServices ");

	}

	@Override
	public void neuroServices() {
		System.out.println(" FH --dentalServices ");

	}
	
	//India
	@Override
	public void entServices() {
		System.out.println(" FH --entServices ");
	}

	@Override
	public void cardioServices() {
		System.out.println(" FH --cardioServices");
		
	}
	
	//individual 
	public void medicaltraining () {
		System.out.println("FH -- medicaltraining");
	}
	public void optServices () {
		System.out.println("FH -- optServices ");
	}

	@Override
	public void emergencyServices() {   //methods common in all (implemented ones )
		System.out.println("FH -- emergencyServices ");
		
	}
	@Override
	public void medicalRnD () {  
		System.out.println(" FH  RnD ");
	}

	@Override
	public void covidVaccination() {
		System.out.println( " FH -- covidVaccination");
		
	}
	
	

}

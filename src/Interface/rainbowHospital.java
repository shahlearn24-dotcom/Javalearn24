package Interface;

public class rainbowHospital extends FortisHospital{
	
	public void Hypertension () {
		System.out.println(" rainbowHospital -- Hypertension");
	}
	public void Stenosis () {
		System.out.println(" rainbowHospital -- Stenosis");
	}
	
	@Override
	public void covidVaccination() {
		System.out.println( " rainbowHospital- covidVaccination");
	}

}

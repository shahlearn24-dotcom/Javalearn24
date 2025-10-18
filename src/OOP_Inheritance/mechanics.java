package OOP_Inheritance;

public class mechanics extends science {
	
	String contribution = "98%" ;
	
	public void Traction () {
		System.out.println(" mechanics- Traction");
	}
	public void Electromagnetism () {
		System.out.println(" mechanics-- Electromagnetism");
	}
	public void Hydrodynamics () {
		System.out.println(" mechanics-- Hydrodynamics");
	}
	public void  Electrochemistry () {
		System.out.println(" mechanics-- Electrochemistry");
	}
	public void  Entropy () {
		System.out.println(" mechanics--Entropy ");
	}
	public void  Piezoelectricity  () {
		System.out.println(" mechanics-- Piezoelectricity");
	}
	
	@Override
	public void Optics () {
		System.out.println(" MECHANICS---Optics ");
	}
	
	

}

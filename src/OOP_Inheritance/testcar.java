package OOP_Inheritance;

public class testcar {
	
	//final method cannot be overridden but can be inherited 
	// if i make class "final" in nature then it cannot be a parent : preventing inheritance 
	// it will prevent method overriding 
	
	//Static method can be overloaded but cannot be overridden **
	// Private method cannot be overridden **
	// There is no concept of variable overridding 
	// Static method can be overloaded but not overridden as only one copy is avaliable for 
	// all the created objects 
	
	
	public static void main(String[] args) {
		
		bmw q1 = new bmw () ;
		q1.start(); //overridden
		q1.stop(); //inherited
		q1.refuel();//inherited
		q1.autoparking(); //individual
		q1.engine();
		System.out.println(q1.speed);
		bmw.billing();  //parent class can be called using child class method 
		car.billing();  //but if child have same static method then child class method will be called 
		
		
		System.out.println("-------------");
		
		car e1 = new car ();
		e1.start();
		e1.refuel();
		e1.stop();
		e1.engine();
		
		System.out.println("----------");
		
		Audi w1 = new Audi ();
		w1.start();
		w1.thefsafety();
		System.out.println(w1.speed);
		w1.engine();
		
		System.out.println("-----------");
		
		automobile r1 = new automobile() ;
		r1.artificialIntelligence(); //inheritance
		r1.Catalysis(); //inheritance
		r1.centrifugalForce();  //inheritance
		r1.Drag();  //inheritance
		r1.Combustion(); //individual 
		r1.Thermodynamics(); //individual
		r1.Velocity();  //individual
		
		System.out.println("___________");
		
		physics t1 = new physics ();
		t1.artificialIntelligence(); //individual
		t1.Catalysis();  //individual
		t1.centrifugalForce();  //individual
		t1.Drag();  //individual
		t1.Resonance();  //individual
		t1.Electrochemistry(); //inheritance
		t1.Electromagnetism(); //inheritance
		t1.Traction(); //inheritance
		t1.Piezoelectricity();  //inheritance
		
		System.out.println("-------------------");
		
		mechanics y1 = new mechanics ();
		y1.Electrochemistry(); //individual
		y1.Electromagnetism();
		y1.Entropy();
		y1.Traction();
		y1.Aerodynamics(); //inheritance
		y1.Friction();
		y1.gyroscopicEffect();
		y1.potentialEnergy();
		
		System.out.println("------------------------");
		science u1 = new science ();
		u1.Aerodynamics(); //individual
		u1.gyroscopicEffect();  //individual
		u1.inertia();  //individual
		u1.kineticEnergy(); //individual
		u1.Momentum();  //individual
		
		System.out.println("----------------");
		//parent class = child class
		science i2 = new mechanics() ; //TOP CASTING OR UP CASTING
		i2.Optics (); //override
		i2.Aerodynamics(); //inherited 
		i2.Friction(); //inherited 
		i2.gyroscopicEffect(); //inherited 
		i2.inertia();  //inherited 
		System.out.println(i2.contribution); //method taken from parent class 
		
		System.out.println("--------------------");
		physics o1 = new automobile();
		o1.artificialIntelligence(); //@override 
		o1.Electrochemistry();
		o1.Entropy();
		o1.Hydrodynamics();
		o1.Catalysis();
		o1.centrifugalForce();
		o1.Drag();
		o1.Friction();
		
		
		System.out.println("-----------");
		//child class object can be referred by parent class reference variable **
		//TOP CASTING / UP CASTING
		//child class cannot be accessed (individual nature)
		car e2 = new bmw ();
		e2.start(); //here overridden method is called 
		e2.refuel(); //inherited 
		e2.stop();//inherited
		System.out.println(e2.speed); //top casting method is not applied for variables 
										// and its taken from parent class 
		e2.engine();
		
		
		
	}

}

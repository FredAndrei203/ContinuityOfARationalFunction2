package theContinuityOfARationalFunction;

//This class represents the terms of a polynomial function. It allows the storing and usage of a term's coefficient and power.
public class Term {
	//Variables for the coefficient and power.
	private double coefficient;
	private int power;
	
	//Constructor for initializing their values.
	Term(){
		coefficient = 0;
		power = 0;
	}
	
	//A setter method for coefficient. Parameter coefficient is the new value for the coefficient.
	public void setCoefficient(double coefficient) {
		this.coefficient = coefficient;
	}
	
	//Setter method for power. Parameter power is the new value for the power.
	public void setPower(int power) {
		this.power = power;
	}
	
	//Getter method for coefficient. Returns the coefficient's value (a double).
	public double getCoefficient() {
		return coefficient;
	}
	
	//Getter method for power. Returns the power's value (an integer).
	public int getPower() {
		return power;
	}
}

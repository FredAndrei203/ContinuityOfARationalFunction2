package theContinuityOfARationalFunction;

import javax.swing.JOptionPane;

/*This class describes the attributes and what can be done to a polynomial function. It allows the storing and usage
 *  of the number of terms of the function, and the usage of the function to solve for its value at x.*/
public class PolynomialFunc {
	//This is an attribute describing the number of terms.
	private int no_of_terms = 0;
	
	/*The two methods below are getters and setters for the attribute: number of terms. Parameter n is the number of terms entered
	 * by the user.*/
	public void setNo_of_terms(int n) {
		no_of_terms = n;
	}
	public int getNo_of_terms() {
		return no_of_terms;
	}
	
	/*This method returns an object of Term that contains the power and coefficient of a term. In this method, the user is prompted
	 * to enter the coefficient and power of a term. Parameter i refers the nth term to be returned.*/
	public Term inputTerms(int i) {
		
		//This declares an object of Term to record the coefficient and power.
		Term current_term = new Term();
		
		/*This line declares the memory location for the inputs of coefficient and power,*/
		String input_coefficient, input_power,
			message_coefficient = "Enter coefficient of term no."+(i+1)+"\n(Clicking Cancel causes error)",
			title_coefficient = "Enter Coefficient of Terms", 
			message_power = "Input the power of term no."+(i+1)+"\n(Clicking Cancel or entering a non-integer causes error)"
					+ "\nNote that polynomials only have positive powers", 
			title_power = "Enter Power of Terms";
		/*This do-while statement repeatedly calls a prompt to user to enter a coefficient of the term. It is repeated in case
		 * a number is not entered.*/
		do
			//Prompts the user to enter the coefficient of the term.
			input_coefficient = JOptionPane.showInputDialog(null, message_coefficient, title_coefficient,
					JOptionPane.QUESTION_MESSAGE);
		//Static method inside the while statement checks if input is a number or not.
		while(IdentifyInputValidity.numberChecker(input_coefficient) == false);
		//Sets the coefficient attribute of the object of term with the input that is converted to double.
		current_term.setCoefficient(Double.parseDouble(input_coefficient));
		
		//This do-while statement does the same as the one before it.
		do
			//Prompts the user to enter the power of the term.
			input_power = JOptionPane.showInputDialog(null, message_power, title_power, JOptionPane.QUESTION_MESSAGE);
		while(IdentifyInputValidity.numberChecker(input_power) == false);
		//Sets the power attribute of the object of term with the input that is converted to integer.
		current_term.setPower(Integer.parseInt(input_power));
		return current_term;
	}
	
	/*This method creates and returns a string that represents the polynomial function. Parameter terms are the polynomial's terms,
	 * to be used for constructing the polynomial's string.*/
	public String printFunctionString(Term[] terms) {
		//An array containing the terms of the polynomial function is created.
		String [] poly_func = new String[no_of_terms];
		
		//This for loop assigns the terms as strings inside the array.
		for(int i = 0; i < no_of_terms; i++) {
			
			//First, the term is checked whether it has an x variable or not.
			if(terms[i].getPower() > 0)
				//If the coefficient is more than zero, the String of the term will have a plus sign and an x with a power.
				if(terms[i].getCoefficient() > 0) {
					String current_term = new String("+"+terms[i].getCoefficient()+"x^"+terms[i].getPower());
					//Then it is stored inside the array.
					poly_func[i] = current_term;
				}
				//If the coefficient is less than zero, then the string is made the same, except without the plus sign.
				else {
					String current_term = new String(terms[i].getCoefficient()+"x^"+terms[i].getPower());
					poly_func[i] = current_term;
				}
			//This happens when the power is zero.
			else
				//If the coefficient is less than zero, then the string of the term will have a plus sign.
				if(terms[i].getCoefficient() > 0) {
					String current_term = new String("+"+terms[i].getCoefficient());
					poly_func[i] = current_term;
				}
				//else, the term will just be converted to string as is.
				else {
					String current_term = new String(String.valueOf(terms[i].getCoefficient()));
					poly_func[i] = current_term;
				}
		}
		//This joins the String array together as one string.
		String function = String.join("",poly_func);
		return function;
	}
	
	/*This method returns the value of the function at x in double form. Parameter x is the number to be substituted to the
	 * variable. Parameter terms refer to the polynomial's terms to be used in the computation.*/
	public double solveFunction(double x, Term[] terms) {
		//The for loop adds all the values of each terms.
		double y = 0;
		for(int i = 0; i < no_of_terms; i++) {
			y += terms[i].getCoefficient()*Math.pow(x, terms[i].getPower());
		}
		return y;
	}
}

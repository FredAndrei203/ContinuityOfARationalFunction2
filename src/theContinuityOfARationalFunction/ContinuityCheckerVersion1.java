package theContinuityOfARationalFunction;

import javax.swing.JOptionPane;

/*An abstract class containing the tools to find the continuity of a rational function. It records whether the function is
 * continuous or not and the discontinuity type. Furthermore, it contains the methods for determining discontinuity type,
 * and for finding discontinuity at a point. Lastly, it contains the methods for outputing the results.*/
abstract class ContinuityCheckerVersion1 {
	
	//Variables storing the result of the check and the type of discontinuity.
	private int result, discontinuity;
	//Just an String array of the names of the discontinuities.
	private String discontinuity_types[] = {"Removable", "Infinity"};
	
	
	//Setter for the variable result. Parameter result is the variable result's new value.
	public void setResult(int result) {
		this.result = result;
	}
	
	//Setter for the variable discontinuity. Parameter discontinuity is the variable result's new value.
	public void setDiscontinuity(int discontinuity) {
		this.discontinuity = discontinuity;
	}
	
	/*An abstract void method for deciding to check continuity for a point, interval, or not to check at all. Parameter num_terms
	 * and deno_terms refer to the numerator and denominator's terms, respectively, the parameter r_function refers to the object
	 * the rational function being evaluated.*/
	abstract void CheckContinuityOrNot(Term[] num_terms, Term[] deno_terms, RationalFunction r_function);
	
	/*A method that checks continuity at a point and returns the results. Parameter x is the x value of the point, parameter
	 * num_terms and deno_terms refer to the to the numerator and denominator's terms, respectively, the parameter r_function refers
	 * to the object containing the rational function being evaluated.*/
	public int checkContinuity(double x, Term[] num_terms, Term[] deno_terms, RationalFunction r_function) {
		//Checks if the denominator doesn't have a root at the value x.
		if(r_function.solvePolynomialFunction(1, x, num_terms, deno_terms) != 0) {
			return 0;
		}
		//If it has root, then identify discontinuity.
		discontinuity = identifyDiscontinuity(x, num_terms, deno_terms, r_function);
		return 1;
	}
	
	/*A method that returns the discontinuity type in integer form. It checks for the behavior of the difference of the function
	 * values as the substituted values to the rational function approaches the point of concern's x-value. Parameter x is the
	 * x-value of the point of concern, num_terms and deno_terms are the the numerator's and denominator's terms, respectively,
	 * and the parameter r_function is the object containing the rational function of concern.*/
	public int identifyDiscontinuity(double x, Term[] num_terms, Term[] deno_terms, RationalFunction r_function) {
	
		/*An array of function values of type double and size 3 is created. Then, a for loop substitutes values that approach
		 * x into the rational function to find the values, which is stored in the array.*/
		double [] function_values = new double[3];
		for(int i = 0; i < 3; i++) {
			function_values[i] = calculateFunctionValueOnLimitTable(i+1, x, num_terms, deno_terms, r_function);	
		}
		//If the difference between the function values get smaller, then 0 is return. Else, 1 is returned.
		if(Math.abs(function_values[2]-function_values[1]) < Math.abs(function_values[1]-function_values[0]))
			return 0;
		else
			return 1;
	}
	/*A method that calculates the rational's value with a value near the x-value of the point, and returns that value of type
	 * double. Parameter i determines how close the value to be substituted to the rational function is to x, parameter x is the
	 * x-value of the point of concern, and parameter num_terms and deno_terms are the the numerator's and denominator's terms,
	 * respectively. Parameter r_function refers to the object containing the rational function of concern.*/
	public double calculateFunctionValueOnLimitTable(int i, double x, Term[] num_terms, Term[] deno_terms,
			RationalFunction r_function) {
		//Finds value near x and solves the rational function.
		double x_i = x - 1/Math.pow(10, i);
		return r_function.solvePolynomialFunction(0, x_i, num_terms, deno_terms)/
				r_function.solvePolynomialFunction(1, x_i, num_terms, deno_terms);
	}
	
	/*A void function that prints the results. it prints whether the function is discontinuous or not, along with its
	 * discontinuity type if the function is discontinuous. It also prints error messages. The messages are listed in a switch
	 * function. The message that appear depend on the results of the continuity check.*/
	public void outputResult() {
		switch(result) {
		case 0:
			JOptionPane.showMessageDialog(null,
					"The function is continuous at x="+IdentifyInputValidity.getUserInput(),
					"Function is continuous",
					JOptionPane.INFORMATION_MESSAGE);
			break;
		case 1:
			JOptionPane.showMessageDialog(null,
					"The function is discontinuous at x="+IdentifyInputValidity.getUserInput()
						+"\nDiscontinuity type: "+discontinuity_types[discontinuity],
					"Function is discontinuous", JOptionPane.INFORMATION_MESSAGE);
			break;
		case 2:
			JOptionPane.showMessageDialog(null,
					"The function is continuous at the closed interval "+IdentifyInputValidity.getUserInput(),
					"Function is continuous", JOptionPane.INFORMATION_MESSAGE);
			break;
		case 3:
			JOptionPane.showMessageDialog(null,
					"The function is discontinuous at the closed interval "+IdentifyInputValidity.getUserInput()
						+"\nDiscontinuity type encountered: "+discontinuity_types[discontinuity],
						"Function is discontinuous",JOptionPane.INFORMATION_MESSAGE);
			break;
		case 4:
			JOptionPane.showMessageDialog(null,
					"You did not input any values",
					"Input error", JOptionPane.ERROR_MESSAGE);
			break;
		case 5:
			JOptionPane.showMessageDialog(null,
					"You entered something in the wrong format.",
					"Input error", JOptionPane.ERROR_MESSAGE);
		default:
			break;
		}
	}
	
	/*A method that prompts the user whether to check for continuity again, to enter a new rational function, or to close
	 * the program. The value returned tells the main program what the user wants from these three.*/
	public int checkAgain() {
		Object options[] = {"Check continuity again", "Enter new rational function", "Exit the program"};
		return JOptionPane.showOptionDialog(null, "Please choose your next action", "Continuity check done",
				JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);
	}
}

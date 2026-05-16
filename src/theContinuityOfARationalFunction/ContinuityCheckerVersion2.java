package theContinuityOfARationalFunction;

/*A child class of ContinuityCheckerVersion1. This class contains a set of methods to check continuity at an interval.*/
public class ContinuityCheckerVersion2 extends ContinuityCheckerVersion1 {
	private double delta_x_divider = 1000000;
	
	/*A method that decides whether to check for continuity at a point, interval, or not at all. Parameter num_terms and deno_terms
	 * refer to the rational function's numerator and denominator terms, respectively. Parameter r_function refers to the rational
	 * function itself and its information.*/
	public void CheckContinuityOrNot(Term[] num_terms, Term[] deno_terms, RationalFunction r_function) {
		switch(IdentifyInputValidity.checkInput()) {
		case 1:
			//Case 1 is called when no input is entered. Sets result variable to 4.
			setResult(4);
			break;
		case 2:
			//Case 2 starts process for checking continuity at a point.
			setResult(checkContinuity(Double.parseDouble(IdentifyInputValidity.extractLowerBoundary()),
					Double.parseDouble(IdentifyInputValidity.extractUpperBoundary()), num_terms, deno_terms, r_function));
			break;
		case 3:
			//Case 3 starts process for checking continuity at an interval.
			setResult(checkContinuity(Double.parseDouble(IdentifyInputValidity.getUserInput()), num_terms, deno_terms, r_function));
			break;
		case 4:
			/*Case 4 just directs user to the dialog box for choosing whether to exit program, enter new rational function, or
			 * to recheck continuity.*/
			setResult(6);
			break;
		default:
			//Default is for when typos are made. Throws an error message to the user.
			setResult(5);
		}
	}
	
	/*Method for checking continuity at an interval. Returns the result in integer value. Parameters lower_boundary and
	 * upper_boundary are the lower and upper boundary of the entered closed interval. Parameters num_terms and deno_terms
	 * refer to the rational function's terms in the numerator and denominator respectively. Parameter r_function refers to the
	 * object containing the rational function's information.*/
	public int checkContinuity(double lower_boundary, double upper_boundary, Term[] num_terms,
			Term[] deno_terms, RationalFunction r_function) {
		/*Checks if the rational function'sdenominator values at the lower and upper boundary have the same sign.
		 * If true, searches for a new lower boundary whose denominator value has a different sign.*/
		if(r_function.solvePolynomialFunction(1, upper_boundary, num_terms, deno_terms)*
				r_function.solvePolynomialFunction(1, lower_boundary, num_terms, deno_terms) > 0) {
			return recheckInterval(lower_boundary, upper_boundary, num_terms, deno_terms, r_function);
		}
		//Checks if the upper boundary is the root of the denominator itself. Starts identifying discontinuity type if true.
		if(r_function.solvePolynomialFunction(1, upper_boundary, num_terms, deno_terms) == 0) {
			setDiscontinuity(identifyDiscontinuity(upper_boundary, num_terms, deno_terms, r_function));
			return 3;
		}
		//Checks if lower boundary is the root of the denominator itself. Starts identifying discontinuity type if true.
		if(r_function.solvePolynomialFunction(1, lower_boundary, num_terms, deno_terms) == 0) {
			setDiscontinuity(identifyDiscontinuity(lower_boundary, num_terms, deno_terms, r_function));
			return 3;
		}
		/*If all the if statements are false, that means the values at the denominator at the lower and upper boundary have
		 * different signs, which prompts the program to find the root of that denominator function.*/
		return getDiscontinuityAtInterval(lower_boundary, upper_boundary, num_terms, deno_terms, r_function);		
	}
	
	/*A method that checks whether the rational function's denominator has a root or not. Returns the result as an integer.
	 * parameters lower_boundary and upper_boundary are the lower and upper boundaries of the close interval entered.
	 * Parameters num_terms and deno_terms are the rational function's terms in the numerator and denominator respectively.*/
	public int recheckInterval(double lower_boundary, double upper_boundary, Term[] num_terms, Term[] deno_terms,
			RationalFunction r_function) {
		//Checks for the absence of root of the denominator polynomial at the interval.
		if(confirmAbsenceOfRoot(lower_boundary, upper_boundary, num_terms, deno_terms, r_function) == true)
			return 2;
		/*If the if statement's boolean returns false, that means a root is present inside the interval, which prompts the
		 * program to find a new lower boundary for employing bracketing methods in finding the root of the denominator
		 * polynomial. Then, it proceeds to find the root within the interval.*/
		lower_boundary = setNewLowerBoundary(lower_boundary, upper_boundary, num_terms, deno_terms, r_function);
		return getDiscontinuityAtInterval(lower_boundary, upper_boundary, num_terms, deno_terms, r_function);
	}
	
	/*A method that confirms the absence of a root of a function at a closed interval. Returns true if there is no root found.
	 * Parameter's lower_boundary and upper_boundary are the lower and upper boundary of the interval. Parameters num_terms
	 * and deno_terms are the rational function's terms at the numerator and denominator, respectively. Parameter r_function is
	 * the object containing the rational function of concern.*/
	public boolean confirmAbsenceOfRoot(double lower_boundary, double upper_boundary, Term[] num_terms, Term[] deno_terms,
			RationalFunction r_function) {
		//This for loop checks for values of x inside the closed interval for the root.
		for(int i = 1; i < delta_x_divider; i++)
			if(r_function.solvePolynomialFunction(1, reevaluateLowerBoundary(i, lower_boundary, upper_boundary),
					num_terms, deno_terms)*r_function.solvePolynomialFunction(1, upper_boundary, num_terms, deno_terms) <= 0)
				return false;
		return true;
	}
	
	/*A method for setting a new lower boundary. It searches for a lower boundary that gives a function value that has a
	 * different sign to the denominator function value at the upper boundary to prepare for bracketing methods. Parameters
	 * lower_boundary and upper_boundary are the lower and upper boundary of the interval entered, parameter num_terms and
	 * deno_terms are the rational function's terms at the numerator and denominator, respectively.*/
	public double setNewLowerBoundary(double lower_boundary, double upper_boundary, Term[] num_terms, Term[] deno_terms, 
			RationalFunction r_function) {
		//j refers to the place of the nth x-value, i is for the value to be added to the old lower boundary to get that new value.
		int i = 1, j = 1;
		//while loop for looking through the x-values
		while(j < delta_x_divider) {
			//Checks if the function values' signs of the new lower boundary and the upper boundary are different.
			if(r_function.solvePolynomialFunction(1, reevaluateLowerBoundary(i, lower_boundary, upper_boundary),
					num_terms, deno_terms)*r_function.solvePolynomialFunction(1, upper_boundary, num_terms, deno_terms) <= 0)
				j += delta_x_divider;
			else
				i++;
			j++;
		}
		return reevaluateLowerBoundary(i, lower_boundary, upper_boundary);
	}
	
	/*Method for setting a new lower boundary. Returns the value for the new lower boundary. Parameter i is for calculating
	 * the value to be added to the old lower boundary to find the new lower boundary. Parameters lower_boundary and upper_boundary
	 * are the lower and upper boundary of the interval entered.*/
	public double reevaluateLowerBoundary(int i, double lower_boundary, double upper_boundary) {
		return lower_boundary + (upper_boundary - lower_boundary)/delta_x_divider*i;
	}
	
	/*A method employing the bisection method to find the root of the denominator polynomial of the rational function.
	 * Returns the root of the denominator polynomial as a double. Parameters lower_boundary and upper_boundary are the
	 * entered interval's lower and upper boundary. Parameter deno_terms refer to the denominator polynomial's terms.
	 * Parameter r_function refers to the object containing the rational function of concern.*/
	public double approximateRootWithBisectionMethod(double lower_boundary, double upper_boundary, Term[] deno_terms,
			RationalFunction r_function) {
		double bisection = 0;
		do {
			//Finds the average of the lower and upper boundary.
			bisection = (lower_boundary + upper_boundary)/2;
			//If function values' signs of bisection and lower boundary are different, bisection becomes upper boundary.
			if(r_function.solvePolynomialFunction(1, bisection, deno_terms, deno_terms)*
					r_function.solvePolynomialFunction(1, lower_boundary, deno_terms, deno_terms) < 0)
				upper_boundary = bisection;
			//If function values' signs of bisection and lower boundary are same, bisection becomes lower boundary.
			if(r_function.solvePolynomialFunction(1, bisection, deno_terms, deno_terms)*
					r_function.solvePolynomialFunction(1, lower_boundary, deno_terms, deno_terms) > 0)
				lower_boundary = bisection;
			//If the upper boundary is the root itself, return the upper boundary.
			if(r_function.solvePolynomialFunction(1, upper_boundary, deno_terms, deno_terms) == 0)
				return upper_boundary;
			//If lower boundary is the root itself, return the lower boundary.
			if(r_function.solvePolynomialFunction(1, lower_boundary, deno_terms, deno_terms) == 0)
				return lower_boundary;
		//If the bisection is the root, stop the loop, and return bisection.
		}while(r_function.solvePolynomialFunction(1, bisection, deno_terms, deno_terms) != 0);
		return bisection;
	}
	
	/*A method for finding the discontinuity at the interval. It calls the bisection method, and identifies the discontinuity
	 * type of the discontinuity. Parameter lower_boundary and upper_boundary are the lower and upper boundary of the interval.
	 * Parameter num_terms and deno_terms are the rational function's terms at the numerator and the denominator. Parameter
	 * r_function is the object containing the rational function.*/
	public int getDiscontinuityAtInterval(double lower_boundary, double upper_boundary, Term[] num_terms, Term[] deno_terms,
			RationalFunction r_function) {
		double x = approximateRootWithBisectionMethod(lower_boundary, upper_boundary, deno_terms, r_function);
		setDiscontinuity(identifyDiscontinuity(x, num_terms, deno_terms, r_function));
		return 3;
	}
}

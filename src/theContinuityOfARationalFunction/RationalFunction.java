package theContinuityOfARationalFunction;
import javax.swing.*;


/*This is the class describing the attributes and functions of a rational function. This records the information about the
 * rational function, its polynomials and allows the use of the rational function to solve its value at x.*/
public class RationalFunction {
	/*This array of the class instance of PolynomialFunc represents the numerator and denominator polynomial functions
	 *  of the function. The array of string below it is just the name. The objects are put in an array to lessen the
	 *  methods needed to be written for each.*/
	private PolynomialFunc[] numerator_and_denominator = new PolynomialFunc[2];
	private String names_of[] = {"Numerator", "Denominator"};
	
	//This constructor assigns an object of PolynomialFunc into the array.
	RationalFunction() {
			for(int i = 0; i < 2; i++) {
				PolynomialFunc function = new PolynomialFunc();
				numerator_and_denominator[i] = function;
			}
		}
	
	/*This method prompts the user to enter the number of terms the numerator or denominator function has. The parameter
	 * n dictates whether it will ask for the numerator's number of terms, or the denominator's. (0 for numerator, 1 for 
	 * denominator)*/
	public void setPolynomialTermCount(int n) {
		
		//This line initializes the title and texts inside the text box, and declares the memory location for the user's input.
		String input_count, title = "Entering "+names_of[n].toLowerCase()+"\'s Term Count",
				instruction = "Enter the "+names_of[n].toLowerCase()+"\'s number of terms"
						+ "\n(Clicking Cancel or entering a non-integer causes error)";
		
		
		/*This do-while function repeated calls the prompt for entering the term count until an input allowed is entered.
		 * Inside the while function, the input of the user is checked by a number checker to see if the input really is a number
		 * or not. Will repeat if it is not a number.*/
		do
			
			//Prompts the user to enter the term count of the numerator or denominator function.
			input_count = JOptionPane.showInputDialog(null, instruction, title, JOptionPane.QUESTION_MESSAGE);
		//Inside the while is a number checker static method which checks whether the input is a number or not. Returns true if yes.
		while(IdentifyInputValidity.numberChecker(input_count) == false);
		
		//This assigns the input into the numerator or denominator's number of terms attribute as an integer.
		numerator_and_denominator[n].setNo_of_terms(Integer.parseInt(input_count));
	}
	
	/*This method returns the numerator or denominator's number of terms in integer form. Parameter 'n' dictates whether
	 * the method returns the numerator's number of terms or the denominators (0 for numerator, 1 for denominator).*/
	public int acquirePolynomialNo_of_terms(int n) {
		return numerator_and_denominator[n].getNo_of_terms();
	}
	/*This method returns a class instance of the class term which contains the coefficient and power of a term. The parameter
	 * n represents which polynomial will have its terms assigned (0 for numerator, 1 for denominator). Parameter i dictates the
	 * nth term to be returned.*/
	public Term assignPolynomialTerms(int n, int i) {
		return numerator_and_denominator[n].inputTerms(i);
	}
	/*This method returns the numerator or denominator as a String to be displayed. Parameter n dictates which polynomial's string
	 * is returned (0 for numerator, 1 for denominator)*/
	public String getPolynomialFunctionString(Term[] terms, int n) {
		return numerator_and_denominator[n].printFunctionString(terms);
	}
	/*This method prints the numerator or denominator. The parameter terms requests for the terms of the polynomial of concern.
	 * The parameter n dictates whether the polynomial is the numerator or the denominator (0 for numerator, 1 for denominator).*/
	public void printPolynomialFunctionString(Term[] terms, int n) {
		//This line contains the polynomial function's string and the title of the dialog box.
		String message = "Your "+names_of[n].toLowerCase()+" polynomial function is: "+getPolynomialFunctionString(terms, n),
				title = "Polynomial Function On The "+names_of[n]+" complete";
		//Displays the polynomial.
		JOptionPane.showMessageDialog(null, message, title, JOptionPane.INFORMATION_MESSAGE);
	}
	
	/*This method prints the rational functionThe parameter num_term requests for the array of terms of the numerator function,
	 * while the parameter deno_term requests for the array of terms of the denominator.*/
	public void printRationalFunction(Term[] num_term, Term[] deno_term) {
		//This contains the rational function. The methods returned within are for constructing the polynomials' strings.
		String r_func = "Therefore, your rational function is:"
				+ "\nNumerator:"+getPolynomialFunctionString(num_term, 0)
				+ "\nDenominator:"+getPolynomialFunctionString(deno_term, 1);
		//Displays the rational function.
		JOptionPane.showMessageDialog(null, r_func, "Rational Function Constructed", JOptionPane.INFORMATION_MESSAGE);
	}
	
	/*This method substitutes a value to the polynomial, solves it and returns the value in double form. The parameter n dictates
	 * whether the polynomial is the numerator or the denominator (0 for numerator, 1 for denominator). The parameter x is the
	 * value to be substituted to the x variable of the polynomial, and the parameter num_term and deno_term requests for the
	 * array of terms of the numerator and denominator, respectively.*/
	public double solvePolynomialFunction(int n, double x, Term[] num_term, Term[] deno_term) {
		switch(n) {
		case 0:
			return numerator_and_denominator[n].solveFunction(x, num_term);
		default:
			return numerator_and_denominator[n].solveFunction(x, deno_term);
		}
	}
	
	//This static block is an introductory message for the program.
	static {
		String message = "This program checks for the continuity of a rational function at a point or interval.\n\n"
				+ "The program will first ask about the details of the rational function, then it will ask the user\n"
				+ "for a point or interval the of the function the program will check for continuity.\n"
				+ "You may now proceed.";
		JOptionPane.showMessageDialog(null, message, "Rational Function Continuity Checker", JOptionPane.INFORMATION_MESSAGE);
	}
}

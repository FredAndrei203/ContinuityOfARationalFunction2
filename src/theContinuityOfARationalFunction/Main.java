package theContinuityOfARationalFunction;

public class Main {
	public static void main(String[]args) {
		//An integer variable is created for the looping of the do-while function. After that, the main part of the program begins.
		int check_again = 0;
		do {
			//An object that represents a rational function and its data. Will be used to store and use the rational function
			RationalFunction r_function = new RationalFunction();
			
			/*The next section records the numerator polynomial function of the rational function. The reason there is an array
			 * is because there are no current ways allowed to initialize the size of an array inside a class.*/
			
			//This records the number of terms.
			r_function.setPolynomialTermCount(0);
			//This will store the information for each terms.
			Term[] num_terms = new Term[r_function.acquirePolynomialNo_of_terms(0)];
			//This assigns an object representing each term inside the array.
			for(int i = 0; i < r_function.acquirePolynomialNo_of_terms(0); i++)
				num_terms[i] = r_function.assignPolynomialTerms(0, i);
			//This displays the numerator polynomial function entered.
			r_function.printPolynomialFunctionString(num_terms, 0);
			
			//The next section works similar to the previous, except it is for the denominator polynomial function.
			
			r_function.setPolynomialTermCount(1);
			Term[] deno_terms = new Term[r_function.acquirePolynomialNo_of_terms(1)];
			for(int i = 0; i < r_function.acquirePolynomialNo_of_terms(1); i++)
				deno_terms[i] = r_function.assignPolynomialTerms(1, i);
			r_function.printPolynomialFunctionString(deno_terms, 1);
			
			//This displays the numerator and the denominator functions of the rational function.
			r_function.printRationalFunction(num_terms, deno_terms);
			
			
			//The next section begins to check for continuity.
			
			//the integer is assign with the value zero to enter the loop. Then, the looping begins.
			check_again = 0;
			while(check_again == 0) {
				/*this prompts the user to input an x value or a closed interval to check continuity
				 * at a point or interval, respectively*/
				IdentifyInputValidity.inputPointOrInterval();
				//An object representing the actions for checking continuity is created.
				ContinuityCheckerVersion2 check_continuity = new ContinuityCheckerVersion2();
				//This calls a method to decide whether to check continuity at a point, at an interval, or not at all.
				check_continuity.CheckContinuityOrNot(num_terms, deno_terms, r_function);
				//This calls a method to simply output the results.
				check_continuity.outputResult();
				/*This calls a method with return value integer to decide whether to exit this loop, to repeat the whole program,
				 * or to exit the program*/
				check_again = check_continuity.checkAgain();
			}
		}while(check_again == 1);	
	}
}
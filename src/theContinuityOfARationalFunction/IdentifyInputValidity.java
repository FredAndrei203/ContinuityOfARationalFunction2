package theContinuityOfARationalFunction;

import javax.swing.JOptionPane;

/*This is a class for validating the input of the user. It checks for syntax errors, if the entered text is a number, and it has
 * tools for converting strings into numbers for entered intervals.*/
public class IdentifyInputValidity {
	//String variable for the user input.
	static String user_input;
	
	//Method for prompting the user to input whether to check for continuity at a point, interval, or not at all.
	static void inputPointOrInterval() {
		String instructions ="Time to check the continuity of the rational function"
				+ "\n-Check continuity at a point: Enter value for x"
				+ "\n-Check continuity at an interval: Enter a closed interval in the format [a,b] where a<b"
				+ "\n-If you're done, please press cancel."
				+ "\nNot following any of these rules repeats this dialog box.";
		user_input = JOptionPane.showInputDialog(null, instructions, "Checking continuity at...", JOptionPane.PLAIN_MESSAGE);
	}
	
	//Getter method for user_input. Returns the string literal of user_input.
	static String getUserInput() {
		return user_input;
	}
	
	/*A method for checking the input. Returns the validity of the input in the form of integers. Used for identifying a number,
	 * an interval, an empty text, or when a user cancels input.*/
	static int checkInput() {
		//If user cancelled.
		if(user_input == null)
			return 4;
		//If no input.
		if(user_input.length() == 0)
			return 1;
		//Checks if the entered interval has the right syntax.
		if(user_input.startsWith("[") == true && user_input.endsWith("]") == true && user_input.contains(",") == true) {
			if(numberChecker(extractLowerBoundary()) == true && numberChecker(extractUpperBoundary()) == true)
				return 2;
		}
		//Checks if input is only a number.
		if(numberChecker(user_input) == true)
			return 3;
		//If typos are made.
		return 5;
	}
	
	/*A method for checking if the String of concern is a number. Returns true if yes. Parameter input is the String of concern.*/
	static boolean numberChecker(String input) {
		//Checks if no input.
		if(input.length() == 0)
			return false;
		//For checking the characters of the string.
		int i = 0;
		//For checking if there is only one decimal point.
		boolean decimal_placed = false;
		//For checking if there is a negative sign.
		if(input.startsWith("-") == true)
			i++;
		
		//Checks each characters of the string.
		while(i < input.length()) {
			//Extracts that character as substring.
			String suspected_number = input.substring(i, i+1);
			//Checks for decimal point.
			if(suspected_number.compareTo(".") == 0 && decimal_placed == false)
				decimal_placed = true;
			else
				//Checks if substring is a number.
				if(suspected_number.compareTo("0") < 0 || suspected_number.compareTo("9") > 0)
					return false;
			i++;
		}
		//Return true if string is number.
		return true;
	}
	/*A method for extracting the substring containing the lower boundary of an interval. Returns a substring of the user's input
	 * that contains the lower boundary of the interval.*/
	static String extractLowerBoundary() {
		int left_bracket_index = user_input.indexOf('[');
		int comma_index = user_input.indexOf(',');
		return user_input.substring(left_bracket_index+1, comma_index);
	}
	
	/*A method for extracting the substring containing the upper boundary of an interval. Returns a substring of the user's input
	 * that contains the upper boundary of the interval.*/
	static String extractUpperBoundary() {
		int right_bracket_index = user_input.indexOf(']');
		int comma_index = user_input.indexOf(',');
		return user_input.substring(comma_index+1, right_bracket_index);
	}
}

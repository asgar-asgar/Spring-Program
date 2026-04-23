package SpringBasic._21_BasicOf_Logging_API;

import java.util.logging.Level;
import java.util.logging.Logger;

public class Test {

	public static void main(String[] args) {
		System.out.println("starting of main method");
		
		Logger logger = Logger.getLogger("Test");
		logger.log(Level.SEVERE, "This is an important message for you");
		logger.log(Level.WARNING, "This is warning message");
		logger.log(Level.INFO, "This log will print on the console");  //this statement will print after "end of main method" statement i think because if info Level
		
		
		System.out.println("end of main method");
	}
}

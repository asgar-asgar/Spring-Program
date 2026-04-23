package SpringBasic._21_BasicOf_Logging_API;

import java.nio.file.SimpleFileVisitor;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class Calculator {
	public static void main(String[] args) throws Exception
	{
		FileHandler fileHandler = new FileHandler("D:/abc.log", true);   //true for appending the new log and old log file 
		SimpleFormatter sf = new SimpleFormatter();
		fileHandler.setFormatter(sf);
		
		
		
		
		int n1= 10;
		int n2 = 5;
		String symbol = "+";
		int res;
		
		Logger logger = Logger.getLogger("Calculator");
		logger.addHandler(fileHandler);
		//logger.setLevel(Level.WARNING) it only store or print waring log or log which has more priority(like SEVERE) this works on any Lelvel
		logger.log(Level.INFO, "user number1 "+ n1 );
		logger.log(Level.INFO, "user number2 "+ n2);
		logger.log(Level.SEVERE, "Symbol "+ symbol);
		
		
		switch (symbol) 
		{
		case "+":
		{
			res = n1+n2;
			logger.log(Level.INFO, "Result "+res);
			break;
		}
		case "-":
		{
			res = n1- n2;
			logger.log(Level.INFO, "Result "+res);
			break;
		}
		case "*":
		{
			res = n1*n2;
			logger.log(Level.INFO,"Result "+ res);
			break;
		}
		case "/":
		{
			res = n1/n2;
			logger.log(Level.INFO, "Result "+ res);
			break;
		}
		default:
			System.out.println("wrong entered sysmbol");
		}
	}

}

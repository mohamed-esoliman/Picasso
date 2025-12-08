
package picasso.view.commands;

import java.io.File;
import java.io.FileNotFoundException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

/**
 * Generates a completely random expression.
 * 
 * @author Kriya Shah
 */
public class RandomExpressionGenerator {
	
	//Allows access to the functions.conf and operations.prop files.
	private static File noArg = new File("txt", "noArg.txt");
	private static File unary = new File("txt", "unary.txt");
	private static File binary = new File("txt", "binary.txt");
	private static File image = new File("txt", "image.txt");
	
	//---------------------------CLASS VARIABLES--------------------------------------
	
	/** A list of all the implemented no argument functions, as strings */
	private static List<String> noArgFunctions = noArgFunctionsList();
	
	/** A list of all the implemented unary functions, as strings */
	private static List<String> unaryFunctions = unaryFunctionsList();
	
	/** A list of all the implemented image functions, as strings */
	private static List<String> imageFunctions = imageFunctionsList(); 
	
	/** A list of all the implemented operations, as strings */
	private static List<String> operations = operationsList();
	
	//---------------------------INSTANCE VARIABLES------------------------------------
	
	/** The total number of functions in the randomly generated expression. */
	private int totalFuncs;
	
	/** The total number of operators in the randomly generated expression. */
	private int totalOpers;
	
	/** The total number of nesting in the randomly generated function. */
	private int totalNest;
	
	
	
	/**
	 * The constructor for the RandomExpressionGenerator class.
	 */
	public RandomExpressionGenerator() {
		Random funcs = new Random();
		Random opers = new Random();
		Random nest = new Random();
		
		totalFuncs = funcs.nextInt(21);
		totalOpers = opers.nextInt(21);
		totalNest = nest.nextInt(21);
	}
	
	
	//-----------------------Methods handle filling the class variable lists----------------------------
	
	/**
	 * Creates a list of all the no argument functions that have been implemented.
	 * 
	 * @return a list of the no argument functions that have been implemented.
	 */
	private static List<String> noArgFunctionsList() {
		Scanner scanner = null;
		List<String> list = new ArrayList<>();
		
		try {
			scanner = new Scanner(noArg);
			while (scanner.hasNextLine()) {
				list.add(scanner.nextLine().trim());
			}
		} 
		catch (FileNotFoundException e) {
			e.printStackTrace();
		} 
		
		return list;
	}
	
	
	/**
	 * Creates a list of all the unary functions that have been implemented.
	 * 
	 * @return a list of the unary functions that have been implemented.
	 */
	private static List<String> unaryFunctionsList() {
		Scanner scanner = null;
		List<String> list = new ArrayList<>();
		
		try {
			scanner = new Scanner(unary);
			while (scanner.hasNextLine()) {
				list.add(scanner.nextLine().trim());
			}
		} 
		catch (FileNotFoundException e) {
			e.printStackTrace();
		} 
		
		return list;
	}
	
	
	/**
	 * Creates a list of all the image functions that have been implemented.
	 * 
	 * @return a list of the image functions that have been implemented.
	 */
	private static List<String> imageFunctionsList() {
		Scanner scanner = null;
		List<String> list = new ArrayList<>();
		
		try {
			scanner = new Scanner(image);
			while (scanner.hasNextLine()) {
				list.add(scanner.nextLine().trim());
			}
		} 
		catch (FileNotFoundException e) {
			e.printStackTrace();
		} 
		
		return list;
	}
	
	/**
	 * Creates a list of all the operations that have been implemented.
	 * 
	 * @return a list of the operations that have been implemented.
	 */
	private static List<String> operationsList() {
		Scanner scanner = null;
		List<String> list = new ArrayList<>();
		
		try {
			scanner = new Scanner(binary); 
			while (scanner.hasNextLine()) {
				list.add(scanner.nextLine().trim());
			}
		} 
		catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		
		return list;
	}
	
	//---------------------------GETTER METHODS-------------------------------------
	
	/**
	 * Returns the value of the getTotalFuncs instance variable.
	 * 
	 * @return the value of the getTotalFuncs instance variable.
	 */
	public int getTotalFuncs() {
		return totalFuncs;
	}
	
	public int getTotalOpers() {
		return totalOpers;
	}
	
	public int getTotalNest() {
		return totalNest;
	}
	
	public static List<String> getNoArgFunctions() {
		return noArgFunctions;
	}
	
	public static List<String> getUnaryFunctions() {
		return unaryFunctions;
	}
	
	public static List<String> getImageFunctions() {
		return imageFunctions;
	}
	public static List<String> getOperations() {
		return operations;
	}
	
	public static void main(String[] args) {
		List<String> l1 = getNoArgFunctions();
		List<String> l2 = getUnaryFunctions();
		List<String> l3 = getImageFunctions();
		List<String> l4 = getOperations();
		
		System.out.println(l1);
		System.out.println(l2);
		System.out.println(l3);
		System.out.println(l4);
	}
}

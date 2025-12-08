
package picasso.view.commands;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

import picasso.view.ButtonPanel;
import picasso.view.commands.Evaluator;
import picasso.model.Pixmap;
import picasso.util.Command;
import picasso.parser.language.expressions.RandomPicasso;

/**
 * Generates a completely random expression.
 * 
 * @author Kriya Shah
 * @author Mohamed Soliman
 */
public class RandomExpressionGenerator implements Command<Pixmap> {
	
	//---------------------------CLASS VARIABLES--------------------------------------
	
	private static File noArg = new File("txt", "noArg.txt");
	private static File unary = new File("txt", "unary.txt");
	private static File binary = new File("txt", "binary.txt");
	private static File image = new File("txt", "image.txt");
	private static File images = new File("images");
	
	
	/** A list of all the implemented no argument functions, as strings */
	private static List<String> noArgFunctions = noArgFunctionsList();
	
	/** A list of all the implemented unary functions, as strings */
	private static List<String> unaryFunctions = unaryFunctionsList();
	
	/** A list of all the implemented image functions, as strings */
	private static List<String> imageFunctions = imageFunctionsList(); 
	
	/** A list of all the implemented operations, as strings */
	private static List<String> operations = operationsList();
	
	/** A string array containing the images in the images folder */
	private static String[] imagesList = imageList();
	
	//---------------------------INSTANCE VARIABLES------------------------------------
	
	/** The total number of nesting in the randomly generated function. */
	private int totalNest;
	
	/** The ButtonPanel object into which the program will read the input from the file. */
	private ButtonPanel buttonPanel;
	
	/** The Evaluator object that the program will use to evaluate the expression read from the file. */ 
	private Evaluator evaluator;
	
	
	//-------------------------------------CONSTRUCTORS--------------------------------
	
	/**
	 * The constructor for the RandomExpressionGenerator class.
	 */
	public RandomExpressionGenerator(ButtonPanel bp, Evaluator e) {
		Random r = new Random();
		totalNest = r.nextInt(15);
		
		buttonPanel = bp;
		evaluator = e;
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
	
	/**
	 * Created a string array of all the images in the images folder.
	 * 
	 * @return a string array of all the images the images folder.
	 */
	private static String[] imageList() {
		return images.list();
	}
	
	
	//---------------------------GETTER METHODS-------------------------------------
	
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
	
	
	//------------------------------Random Expression Generator Methods------------------------
	
	public String generateExpression(int depth) {
		
		if (depth <= 0) {
			return terminate();
		}
		
		Random r = new Random();
		
		int option = r.nextInt(4);
		
		if (option == 0) {
			return unary(depth);
		}
		
		if (option == 1) {
			return image(depth);
		}
		
		if (option == 2) {
			return binary(depth); 
		}
		
		return terminate();		
	}
	
	
	private String unary(int depth) {
		Random r = new Random();
		
		int size = unaryFunctions.size();
		int i = r.nextInt(size);
		
		String function = unaryFunctions.get(i);
		String inner = generateExpression(depth-1);
		
		return function + "(" + inner + ")";
		
	}
	
	private String noArg() {
		Random r = new Random();
		
		int size = noArgFunctions.size();
		int i = r.nextInt(size);
		
		String function = unaryFunctions.get(i);
		
		return function + "(" + ")";
		
	}
	
	private String image(int depth) {
		Random r = new Random();
		
		int size = imageFunctions.size();
		int size2 = imagesList.length;
		
		int i = r.nextInt(size);
		int j = r.nextInt(size2);
		
		String function = imageFunctions.get(i);
		String image = imagesList[j];
		String inner1 = generateExpression(depth-1);
		String inner2 = generateExpression(depth-1);
		
		return function + "(" + "\"" + image + "\"" + ", " + inner1 + ", " + inner2 +  ")";
		
	}
	
	private String binary(int depth) {
		Random r = new Random();
		
		int size = operations.size();
		int i = r.nextInt(size);
		
		String operation = operations.get(i);
		String inner1 = generateExpression(depth-1);
		String inner2 = generateExpression(depth-1);
		
		return inner1 + operation + inner2;
		
	}
	
	private String terminate() {
		Random r = new Random();
		
		int option = r.nextInt(5);
		
		if (option == 0) {
			return "x";
		}
		
		if (option == 1) {
			return "y";
		}
		
		if (option == 2) {
			double x = r.nextDouble(-1, 1);
			return String.valueOf(x);
		}
		
		if (option == 3) {
			return noArg();
		}
		
		return RandomPicasso.getString();
	}
	
	
	//--------------------------------------OVERRIDE METHODS-----------------------------------
	
	@Override
	public void execute(Pixmap target) {
		int depth = getTotalNest();
		
		String expression = generateExpression(depth);
		buttonPanel.setExpressionText(expression);
		
		evaluator.execute(target);
	}
	
	
	
	//----------------------------------------MAIN----------------------------------------------
	
	public static void main(String[] args) {
		RandomExpressionGenerator reg = new RandomExpressionGenerator();
		
		int depth = reg.getTotalNest();
		
		String expression = reg.generateExpression(depth);
		
		System.out.println(expression);
	}

}

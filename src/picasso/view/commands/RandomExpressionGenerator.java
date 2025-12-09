
package picasso.view.commands;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

import picasso.view.ButtonPanel;
import picasso.model.Pixmap;
import picasso.util.Command;

/**
 * Generates a completely random expression, adds it to the button panel and
 * evaluates it.
 * 
 * @author Kriya Shah
 * @author Mohamed Soliman
 */
public class RandomExpressionGenerator implements Command<Pixmap> {

	// Class variables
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

	// Instance variables

	private Random random;

	/** The total number of nesting in the randomly generated function. */
	private int totalNest;

	/**
	 * The ButtonPanel object into which the program will read the input from the
	 * file.
	 */
	private ButtonPanel buttonPanel;

	/**
	 * The Evaluator object that the program will use to evaluate the expression
	 * read from the file.
	 */
	private Evaluator evaluator;

	// -------------------------------------CONSTRUCTORS--------------------------------

	/**
	 * The constructor for the RandomExpressionGenerator class.
	 */
	public RandomExpressionGenerator(ButtonPanel bp, Evaluator e) {
		this.random = new Random();
		this.buttonPanel = bp;
		this.evaluator = e;
	}

	/**
	 * A constructor with a seed
	 * 
	 * @param seed the seed value
	 */
	public RandomExpressionGenerator(long seed) {
		this.random = new Random(seed);
	}

	/**
	 * Sets the seed for the random number generator
	 * 
	 * @param seed the seed value
	 */
	public void setSeed(long seed) {
		this.random = new Random(seed);
	}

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
		} catch (FileNotFoundException e) {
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
		} catch (FileNotFoundException e) {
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
		} catch (FileNotFoundException e) {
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
		} catch (FileNotFoundException e) {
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

	// Getters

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

	// Random Expression Generator Methods

	/**
	 * Generates a random expression with a randomly determined depth (1-15)
	 * 
	 * @return a randomly generated Picasso expression string
	 */
	public String generate() {
		int depth = random.nextInt(15) + 1;
		return generateExpression(depth);
	}

	/**
	 * Generates a random expression with the given depth
	 * 
	 * @param depth the maximum nesting depth
	 * @return a randomly generated Picasso expression string
	 */
	public String generateExpression(int depth) {
		if (depth <= 0) {
			return terminate();
		}

		int option = random.nextInt(4);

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
		int size = unaryFunctions.size();
		int i = random.nextInt(size);

		String function = unaryFunctions.get(i);
		String inner = generateExpression(depth - 1);

		return function + "(" + inner + ")";
	}

	private String noArg() {
		int size = noArgFunctions.size();
		int i = random.nextInt(size);

		String function = noArgFunctions.get(i);

		return function + "()";
	}

	private String image(int depth) {
		int size = imageFunctions.size();
		int size2 = imagesList.length;

		int i = random.nextInt(size);
		int j = random.nextInt(size2);

		String function = imageFunctions.get(i);
		String imageName = imagesList[j];
		String inner1 = generateExpression(depth - 1);
		String inner2 = generateExpression(depth - 1);

		return function + "(\"" + imageName + "\", " + inner1 + ", " + inner2 + ")";
	}

	private String binary(int depth) {
		int size = operations.size();
		int i = random.nextInt(size);

		String operation = operations.get(i);
		String inner1 = generateExpression(depth - 1);
		String inner2 = generateExpression(depth - 1);

		return "(" + inner1 + " " + operation + " " + inner2 + ")";
	}

	private String terminate() {
		int option = random.nextInt(5);

		if (option == 0) {
			return "x";
		}

		if (option == 1) {
			return "y";
		}

		if (option == 2) {
			double x = random.nextDouble() * 2 - 1; // Range [-1, 1]
			// what we do is we generate a random double between 0 and 1 and then we
			// multiply it by 2 and subtract 1 to get a random double between -1 and 1
			return String.format("%.4f", x);
		}

		if (option == 3) {
			return noArg();
		}

		return generateRandomColor();
	}

	/**
	 * Generates a random RGB color string.
	 * This is needed here because the RandomPicasso class will have a different
	 * random instance, with a different seed
	 * 
	 * @return a random color string
	 */
	private String generateRandomColor() {
		double red = random.nextDouble() * 2 - 1;
		double green = random.nextDouble() * 2 - 1;
		double blue = random.nextDouble() * 2 - 1;
		return String.format("[%.4f, %.4f, %.4f]", red, green, blue);
	}

	// Override Methods

	@Override
	public void execute(Pixmap target) {
		totalNest = random.nextInt(10) + 1;

		String expression = generateExpression(totalNest);
		buttonPanel.setExpressionText(expression);

		evaluator.execute(target);
	}

}

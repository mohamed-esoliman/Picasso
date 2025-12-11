package picasso.generator;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

/**
 * Generates random Picasso expressions using configurable depth and randomness.
 * Supports unary functions, binary operators, and image functions.
 * 
 * @author Mohamed Soliman
 */
public class RandomExpressionGenerator {

    // Class variables - file paths
    private static File noArg = new File("txt", "noArg.txt");
    private static File unary = new File("txt", "unary.txt");
    private static File binary = new File("txt", "binary.txt");
    private static File image = new File("txt", "image.txt");
    private static File images = new File("images");

    // Static lists loaded from files
    
    /** A list of the all the implemented no argument functions. */
    private static List<String> noArgFunctions = noArgFunctionsList();
    
    /** A list of the all the implemented unary functions. */
    private static List<String> unaryFunctions = unaryFunctionsList();
    
    /** A list of the all the implemented image functions. */
    private static List<String> imageFunctions = imageFunctionsList();
    
    /** A list of the all the implemented binary operators. */
    private static List<String> operations = operationsList();
    
    /** A list of images in the image directory. */
    private static String[] imagesList = imageList();

    // Instance variables
    
    /** A random expression generator */
    private Random random;
    
    /** Determines is the random() function can be a part of the randomly generated expression. */
    private boolean allowRandom = true;

    // Constructors

    /**
     * Creates a RandomExpressionGenerator with a random seed
     */
    public RandomExpressionGenerator() {
        this.random = new Random();
    }

    /**
     * Creates a RandomExpressionGenerator with a specific seed
     * Same seed will produce the same sequence of expressions
     * 
     * @param seed the seed value
     */
    public RandomExpressionGenerator(long seed) {
        this.random = new Random(seed);
    }

    /**
     * Creates a RandomExpressionGenerator with a specific seed and random control
     * 
     * @param seed        the seed value
     * @param allowRandom if false, random() won't appear in generated expressions
     */
    public RandomExpressionGenerator(long seed, boolean allowRandom) {
        this.random = new Random(seed);
        this.allowRandom = allowRandom;
    }

    // Seed methods

    /**
     * Sets the seed for the random number generator.
     * 
     * @param seed the seed value
     */
    public void setSeed(long seed) {
        this.random = new Random(seed);
    }

    /**
     * Sets whether random() function is allowed in generated expressions
     * 
     * @param allowRandom true to allow random(), false to exclude it
     */
    public void setAllowRandom(boolean allowRandom) {
        this.allowRandom = allowRandom;
    }

    /**
     * Returns whether random() is allowed in generated expressions
     * 
     * @return true if random() is allowed
     */
    public boolean isAllowRandom() {
        return allowRandom;
    }

    // File loading methods
    
    /**
     * Returns a String list of no argument functions.
     * 
     * @return a list of the no argument function.
     */
    private static List<String> noArgFunctionsList() {
        return loadListFromFile(noArg);
    }

    /**
     * Returns a String list of unary functions.
     * 
     * @return a list of the unary function.
     */
    private static List<String> unaryFunctionsList() {
        return loadListFromFile(unary);
    }
    
    /**
     * Returns a String list of image functions.
     * 
     * @return a list of the image function.
     */
    private static List<String> imageFunctionsList() {
        return loadListFromFile(image);
    }
    
    /**
     * Returns a String list of binary operators.
     * 
     * @return a list of the binary operators.
     */
    private static List<String> operationsList() {
        return loadListFromFile(binary);
    }
    
    /**
     * Returns all lines from a file as a list of strings.
     * 
     * @param file the file to read from.
     * @return all lines from a file as a list of strings.
     */
    private static List<String> loadListFromFile(File file) {
        List<String> list = new ArrayList<>();
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                list.add(scanner.nextLine().trim());
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    /**
     * Returns a list of images the images directory.
     * 
     * @return a list of images from the images directory.
     */
    private static String[] imageList() {
        return images.list();
    }

    // Getters
    
    /**
     * Returns noArgFunctions.
     * 
     * @return noArgFunctions.
     */
    public static List<String> getNoArgFunctions() {
        return noArgFunctions;
    }
    
    /**
     * Returns unaryFunctions.
     * 
     * @return unaryFunctions.
     */
    public static List<String> getUnaryFunctions() {
        return unaryFunctions;
    }
    
    /**
     * Returns imageFunctions.
     * 
     * @return imageFunctions.
     */
    public static List<String> getImageFunctions() {
        return imageFunctions;
    }
    
    /**
     * Returns operations.
     * 
     * @return operations.
     */
    public static List<String> getOperations() {
        return operations;
    }

    // Generation methods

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

    /**
     * Generates a random unary expression
     * 
     * @param depth the maximum nesting depth
     * @return a randomly generated Picasso expression string
     */
    private String unary(int depth) {
        int i = random.nextInt(unaryFunctions.size());
        String function = unaryFunctions.get(i);
        String inner = generateExpression(depth - 1);
        return function + "(" + inner + ")";
    }

    /**
     * Generates a random binary expression
     * 
     * @param depth the maximum nesting depth
     * @return a randomly generated Picasso expression string
     */
    private String binary(int depth) {
        int i = random.nextInt(operations.size());
        String operation = operations.get(i);
        String inner1 = generateExpression(depth - 1);
        String inner2 = generateExpression(depth - 1);
        return "(" + inner1 + " " + operation + " " + inner2 + ")";
    }

    /**
     * Generates a random image expression
     * 
     * @param depth the maximum nesting depth
     * @return a randomly generated Picasso expression string
     */
    private String image(int depth) {
        int i = random.nextInt(imageFunctions.size());
        int j = random.nextInt(imagesList.length);

        String function = imageFunctions.get(i);
        String imageName = imagesList[j];
        String inner1 = generateExpression(depth - 1);
        String inner2 = generateExpression(depth - 1);

        return function + "(\"" + imageName + "\", " + inner1 + ", " + inner2 + ")";
    }

    /**
     * Generates a random no-argument expression
     * 
     * @return a randomly generated Picasso expression string
     */
    private String noArg() {
        int i = random.nextInt(noArgFunctions.size());
        String function = noArgFunctions.get(i);
        return function + "()";
    }

    /**
     * Generates a random terminate expression
     * 
     * @return a randomly generated Picasso expression string
     */
    private String terminate() {
        // If random() is not allowed, use 4 options instead of 5
        int numOptions = allowRandom ? 5 : 4;
        int option = random.nextInt(numOptions);

        if (option == 0) {
            return "x";
        }
        if (option == 1) {
            return "y";
        }
        if (option == 2) {
            double x = random.nextDouble() * 2 - 1;
            return String.format("%.4f", x);
        }
        if (option == 3 && allowRandom) {
            return noArg();
        }
        return generateRandomColor();
    }

    /**
     * Generates a random RGB color string
     * 
     * @return a random color string like "[0.5, -0.3, 0.8]"
     */
    private String generateRandomColor() {
        double red = random.nextDouble() * 2 - 1;
        double green = random.nextDouble() * 2 - 1;
        double blue = random.nextDouble() * 2 - 1;
        return String.format("[%.4f, %.4f, %.4f]", red, green, blue);
    }
}

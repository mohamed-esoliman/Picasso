package picasso.generator;

import picasso.parser.PicassoUserException;

/**
 * Generates Picasso expressions based on an input string
 * 
 * The same input text will always produce the same expression
 * 
 * @author Mohamed Soliman
 */
public class StringExpressionGenerator {

    private RandomExpressionGenerator generator;

    /**
     * Creates a new StringExpressionGenerator
     * Disables random() in generated expressions
     */
    public StringExpressionGenerator() {
        this.generator = new RandomExpressionGenerator();
        this.generator.setAllowRandom(false);
    }

    /**
     * Generates an expression based on the input string
     * The same string will always produce the same expression
     * 
     * @param input the text to generate art from
     * @return a Picasso expression string (without random())
     */
    public String generate(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new PicassoUserException("Input cannot be null or empty");
        }

        // Use the text's hash as a seed
        long seed = input.trim().hashCode();
        generator.setSeed(seed);

        return generator.generate();
    }

    /**
     * Gets the underlying RandomExpressionGenerator
     * 
     * @return the RandomExpressionGenerator instance
     */
    public RandomExpressionGenerator getGenerator() {
        return generator;
    }
}

package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents a quoted string in the Picasso language
 * 
 * @author Mohamed Soliman
 */
public class Quote extends ExpressionTreeNode {

    private String value;

    /**
     * Constructs a Quote expression with the given value
     * 
     * @param value The string value
     */
    public Quote(String value) {
        this.value = value;
    }

    /**
     * Gets the string value of this quote
     * 
     * @return The string value
     */
    public String getValue() {
        return value;
    }

    /**
     * Returns a string representation of this Quote expression
     * 
     * @return A string in the format "Quote: value"
     */
    @Override
    public String toString() {
        return "Quote: " + value;
    }

    /**
     * Evaluates the Quote expression
     * I made it deafault to black for now
     * 
     * @param x The x-coordinate
     * @param y The y-coordinate
     * @return A default RGBColor (black)
     */
    @Override
    public RGBColor evaluate(double x, double y) {
        // Return black as a default
        return new RGBColor(RGBColor.COLOR_MIN, RGBColor.COLOR_MIN, RGBColor.COLOR_MIN);
    }

    /**
     * Checks if this Quote equals another object
     * 
     * @param obj the object to compare with
     * @return true if the quotes are equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Quote)) {
            return false;
        }
        Quote other = (Quote) obj;
        return value.equals(other.value);
    }
}

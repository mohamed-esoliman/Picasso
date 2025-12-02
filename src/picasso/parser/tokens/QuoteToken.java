/**
 * 
 */
package picasso.parser.tokens;

/**
 * Represents a quoted string token in the Picasso language.
 * 
 * @author Mohamed Soliman
 */
public class QuoteToken extends Token {

    private final String value;

    /**
     * Constructs a token representing a quoted string
     * 
     * @param value The string value (without the quotes)
     */
    public QuoteToken(String value) {
        super("Quote Token");
        this.value = value;
    }

    /**
     * Gets the string value of this quote token
     * 
     * @return The string value (without quotes)
     */
    public String getValue() {
        return value;
    }

    /**
     * Returns a string representation of this quote token
     * 
     * @return A string representation in the format "Quote Token: value"
     */
    @Override
    public String toString() {
        return super.toString() + ": " + value;
    }

    /**
     * Checks if this token equals another object
     * 
     * @param obj the object to compare with
     * @return true if the tokens are equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QuoteToken)) {
            return false;
        }
        QuoteToken other = (QuoteToken) obj;
        return value.equals(other.value);
    }

    /**
     * Checks if this token is a constant
     * 
     * @return false, as QuoteToken is not a constant
     */
    @Override
    public boolean isConstant() {
        return false;
    }

    /**
     * Checks if this token is a function
     * 
     * @return false, as QuoteToken is not a function
     */
    @Override
    public boolean isFunction() {
        return false;
    }
}
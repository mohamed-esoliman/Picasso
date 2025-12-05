/**
 * 
 */
package picasso.parser.tokens;

/**
 * Represents an image filename token in the Picasso language
 * 
 * @author Mohamed Soliman
 */
public class ImageToken extends Token {

    private final String value;

    /**
     * Constructs a token representing an image filename
     * 
     * @param value The filename (without the quotes)
     */
    public ImageToken(String value) {
        super("Image Token");
        this.value = value;
    }

    /**
     * Gets the filename value of this image token
     * 
     * @return The filename (without quotes)
     */
    public String getValue() {
        return value;
    }

    /**
     * Returns a string representation of this image token
     * 
     * @return A string representation in the format "Image Token: filename"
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
        if (!(obj instanceof ImageToken)) {
            return false;
        }
        ImageToken other = (ImageToken) obj;
        return value.equals(other.value);
    }

    /**
     * Checks if this token is a constant
     * 
     * @return false, as ImageToken is not a constant
     */
    @Override
    public boolean isConstant() {
        return false;
    }

    /**
     * Checks if this token is a function
     * 
     * @return false, as ImageToken is not a function
     */
    @Override
    public boolean isFunction() {
        return false;
    }
}

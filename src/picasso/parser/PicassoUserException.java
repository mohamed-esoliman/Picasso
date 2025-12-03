package picasso.parser;

/**
 * Describe an exception that occurred during parsing.
 * 
 * @author Sara Sprenkle
 *@author Christian Hindbserg
 */
@SuppressWarnings("serial")
public class PicassoUserException extends RuntimeException {

	public PicassoUserException(String message) {
		super("User Exeption: " + message);
	}

}

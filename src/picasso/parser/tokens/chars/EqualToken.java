package picasso.parser.tokens.chars;

import picasso.parser.language.CharConstants;

/**
 * Represents a equal sign in the Picasso programming language which is used
 * for assignment
 * For example: a = x+y
 * 
 * @author Kidus Tegene
 */
public class EqualToken extends CharToken {

	public EqualToken() {
		super(CharConstants.EQUAL);
	}
	
}

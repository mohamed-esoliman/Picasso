package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * Represents a equal sign in the Picasso programming language which is used
 * for assignment
 * For example: a = x+y
 * 
 * @author Kidus Tegene
 */

public class EqualToken extends CharToken implements OperationInterface {
	public EqualToken() {
		super(CharConstants.EQUAL);
	}
}


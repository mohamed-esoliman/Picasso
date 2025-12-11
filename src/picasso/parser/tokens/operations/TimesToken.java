package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * Represents the multiplication sign token.
 * 
 * @author Mohamed Soliman
 */
public class TimesToken extends CharToken implements OperationInterface {
	public TimesToken() {
		super(CharConstants.STAR);
	}
	

	/*
	 * Returns the order of operation
	 */
	public int orderOfOperation() {
		return OperationInterface.MULTIPLY_OR_DIVIDE_OR_MOD;
	}
}
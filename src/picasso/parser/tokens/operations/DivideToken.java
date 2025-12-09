package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * Represents the divide sign token
 * 
 * @author Brenda Iradukunda
 * 
 */
public class DivideToken extends CharToken implements OperationInterface {
	public DivideToken() {
		super(CharConstants.SLASH);
	}

	/*
	 * Returns the order of operation
	 */
	public int orderOfOperation() {
		return OperationInterface.MULTIPLY_OR_DIVIDE_OR_MOD;
	}
}
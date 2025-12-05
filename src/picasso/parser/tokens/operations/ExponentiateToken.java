package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * Represents the exponentiate sign token
 * 
 * @author Brenda Iradukunda
 * 
 */
public class ExponentiateToken extends CharToken implements OperationInterface {
	public ExponentiateToken() {
		super(CharConstants.CARET);
	}
	
	/*
	 * Returns the order of operation
	 */
	public int orderOfOperation() {
		return OperationInterface.EXPONENTIATE;
	}
}
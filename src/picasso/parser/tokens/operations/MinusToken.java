package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * Represents the minus sign token
 * 
 * @author Brenda Iradukunda
 * 
 */
public class MinusToken extends CharToken implements OperationInterface {
	public MinusToken() {
		super(CharConstants.MINUS);
	}
	
	/*
	 * Returns the order of operation
	 */
	public int orderOfOperation() {
		return OperationInterface.ADD_OR_SUBTRACT;
	}
}
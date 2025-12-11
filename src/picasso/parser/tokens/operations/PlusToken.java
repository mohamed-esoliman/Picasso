package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * Represents the plus sign token.
 * 
 * @author Mohamed Soliman
 */
public class PlusToken extends CharToken implements OperationInterface {
	public PlusToken() {
		super(CharConstants.PLUS);
	}

	
	/*
	 * Returns the order of operation
	 */
	public int orderOfOperation() {
		return OperationInterface.ADD_OR_SUBTRACT;
	}
}

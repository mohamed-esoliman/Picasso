package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * Represents the mod sign token
 * 
 * @author Brenda Iradukunda
 * 
 */
public class ModuloToken extends CharToken implements OperationInterface {
	public ModuloToken() {
		super(CharConstants.MOD);
	}
	
	/*
	 * Returns the order of operation
	 */
	public int orderOfOperation() {
		return OperationInterface.MULTIPLY_OR_DIVIDE_OR_MOD;
	}
}
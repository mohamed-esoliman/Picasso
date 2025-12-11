package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * Represents the equals sign token for variable assignment.
 * For example: a = x + y
 * 
 * @author Mohamed Soliman
 */
public class AssignmentToken extends CharToken implements OperationInterface {
	
	public AssignmentToken() {
		super(CharConstants.EQUAL);
	}
	
	/*
	 * Returns the order of operation
	 */
	public int orderOfOperation() {
		return OperationInterface.ASSIGNMENT;
	}
}


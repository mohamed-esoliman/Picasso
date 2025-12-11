package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * Represents the negation token.
 * 
 * @author Mohamed Soliman
 */
public class NegationToken extends CharToken implements OperationInterface {
	public NegationToken() {
		super(CharConstants.BANG);
	}

	
	/*
	 * Returns the order of operation
	 */
	public int orderOfOperation() {
		return OperationInterface.NEGATION;
	}
}

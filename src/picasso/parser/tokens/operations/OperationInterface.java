package picasso.parser.tokens.operations;

/**
 * A marker interface
 * 
 */
public interface OperationInterface {

	static int ASSIGNMENT = 0;
	static int NEGATION = 1;
	static int ADD_OR_SUBTRACT = 2;
	static int MULTIPLY_OR_DIVIDE = 3;
	static final int MODULO = 3;
	static final int EXPONENTIATE = 4;
	
	/*
	 * Returns an int which represents its order of operation
	 * Higher order means higher precendence
	 */
	public int orderOfOperation();
}

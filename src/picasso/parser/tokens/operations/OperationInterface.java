package picasso.parser.tokens.operations;

/**
 * A marker interface
 * 
 */
public interface OperationInterface {

	static int NEGATION = 4;
	static int EXPONENTIATE = 3;
	static int MULTIPLY_OR_DIVIDE_OR_MOD = 2;
	static int ADD_OR_SUBTRACT = 1;
	static int ASSIGNMENT = 0;
	
	/*
	 * Returns an int which represents its order of operation
	 * Higher order means higher precendence
	 */
	public int orderOfOperation();
}

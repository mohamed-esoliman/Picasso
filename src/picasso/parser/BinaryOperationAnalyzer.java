
package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.tokens.Token;

/**
 * Abstract class that parses a function that takes two expressions as parameters.
 * 
 * @author Kriya Shah
 */
public abstract class BinaryOperationAnalyzer implements SemanticAnalyzerInterface {

	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		tokens.pop(); //Remove the token for the binary function.
		
		//Parse the right parameter next, since it should be higher on the stack than the left parameter.
		ExpressionTreeNode paramRight = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		
		//Now parse the left parameter.
		ExpressionTreeNode paramLeft = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		
		return newBinaryNode(paramLeft, paramRight);
		
	}
	
	/**
	 * Abstract method that allows child classes to provide the expression tree nodes for the binary function.
	 * 
	 * @param left left expression tree node.
	 * @param right right expression tree node.
	 * @return The expression tree node for the binary function.
	 */
	protected abstract ExpressionTreeNode newBinaryNode(ExpressionTreeNode left, ExpressionTreeNode right);

}

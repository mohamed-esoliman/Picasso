
package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.tokens.Token;

/**
 * Abstract class that parses an operation that takes one expression as a parameter.
 * 
 * @author Mohamed Soliman
 */
public abstract class UnaryOperationAnalyzer implements SemanticAnalyzerInterface {

	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		tokens.pop(); //Remove the token for the unary operator.
		
		// Just one operator
		ExpressionTreeNode param = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		
		return newUnaryNode(param);
	}
	
	/**
	 * Abstract method that allows child classes to provide the expression tree nodes for the unary operator.
	 * 
	 * @param expression expression tree node.
	 * @return The expression tree node for the unary operator.
	 */
	protected abstract ExpressionTreeNode newUnaryNode(ExpressionTreeNode paramETN);

}

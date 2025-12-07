
package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.tokens.Token;

/**
 * Abstract class that parses a function that takes no expressions as parameters.
 * 
 * @author Kriya Shah
 */
public abstract class NoArgumentFunctionAnalyzer implements SemanticAnalyzerInterface {

	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		tokens.pop(); //Remove the token for the function.
		
		return newNode();
	}
	
	/**
	 * Abstract methods that allows child classes to provide the expression tree node for the
	 * no argument function.
	 * 
	 * @return the expression tree node for the no argument function.
	 */
	protected abstract ExpressionTreeNode newNode();

}

package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.tokens.Token;

/**
 * Interface that all semantic analyzers must implement.
 * 
 * @author Mohamed Soliman
 */
public interface SemanticAnalyzerInterface {

	/**
	 * 
	 * @param tokens in postfix order
	 * @return the root node for the expression represented by the top token
	 */
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens);
}

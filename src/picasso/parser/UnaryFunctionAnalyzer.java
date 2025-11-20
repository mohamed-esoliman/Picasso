package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.tokens.Token;

/**
 * Abstract class that parses a function that takes one expression as a parameter.
 * 
 * @author Sara Sprenkle
 * @author Kriya Shah
 * 
 */
public abstract class UnaryFunctionAnalyzer implements SemanticAnalyzerInterface {

	// TODO: This class isn't useful yet, but seems like it has an opportunity
	// to be useful because of the amount of duplicate code in the analyzers
	// What would be helpful for this class to do?
	 
	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		tokens.pop(); //Remove the token for the unary function.
		
		ExpressionTreeNode paramETN = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		
		return newNode(paramETN);
	}
	
	/**
	 * Abstract method that allows child classes to provide the
	 * expression tree node for the unary function.
	 * 
	 * @param paramETN
	 * @return the expression tree node for the unary function.
	 */
	protected abstract ExpressionTreeNode newNode(ExpressionTreeNode paramETN);

}

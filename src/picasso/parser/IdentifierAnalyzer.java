package picasso.parser;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.language.expressions.*;

/**
 * Handle an identifier token 
 * 
 * @author Sara Sprenkle
 *
 */
public class IdentifierAnalyzer implements SemanticAnalyzerInterface {

	static Map<String, ExpressionTreeNode> idToExpression = new HashMap<String, ExpressionTreeNode>();

	static {
		// We always have x and y defined.
		idToExpression.put("x", new X());
		idToExpression.put("y", new Y());
	}
	
	
	/**
	 * Method to update our map idToExpression with new variable names
	 * It is called for the execute() method of the Equal
	 * 
	 * @param variableName the variable that we are saving/assigning 
	 * @param expression   the expression that we save to the variable
	 */
	public static void setIdToExpression(String variableName, ExpressionTreeNode expression) {
		idToExpression.put(variableName, expression);
	}
	

	/**
	 * 
	 * Method to get the expression associated with a variable.
	 * Throws a NoSuchElementException if variable does not exist 
	 * 
	 * @param variableName the name of the variable we want to get the expression for  
	 * @return ExpressionTreeNode representing the expression for the variable
	 * @throws NoSuchElementException if the variable does not exists
	 */
	public static ExpressionTreeNode getIdToexpression(String variableName) throws NoSuchElementException {
		ExpressionTreeNode expression =  idToExpression.get(variableName);
		if (expression == null) {
			throw new NoSuchElementException("Variable does not exist");
		}
		return expression;
	}

	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		IdentifierToken t = (IdentifierToken) tokens.pop();
		String id = t.getName();
		ExpressionTreeNode mapped = idToExpression.get(id);
		if (mapped != null) {
			return mapped;
		}

		// TODO : What should we do if we don't recognize the identifier?
		// Is that an error? Or, could there a valid reason?
		// Answer: (KIDUS) it could be the case that the variable has not been assigned yet
		return new Variable(t.getName());
	}

}

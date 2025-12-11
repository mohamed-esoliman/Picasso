package picasso.parser;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;

/**
 * Handles identifier tokens, including variables x, y, and user-defined variables.
 * 
 * @author Mohamed Soliman
 */
public class IdentifierAnalyzer implements SemanticAnalyzerInterface {

	static Map<String, ExpressionTreeNode> idToExpression = new HashMap<String, ExpressionTreeNode>();

	static {
		// We always have x and y defined.
		idToExpression.put("x", new X());
		idToExpression.put("y", new Y());
	}

	/**
	 * Assigns an expression to a variable name.
	 * 
	 * @param variableName the variable to assign
	 * @param expression   the expression to assign to the variable
	 */
	public static void setIdToExpression(String variableName, ExpressionTreeNode expression) {
		idToExpression.put(variableName, expression);
	}

	/**
	 * Gets the expression associated with a variable.
	 * 
	 * @param variableName the name of the variable
	 * @return the expression tree node for the variable
	 */
	public static ExpressionTreeNode getIdToexpression(String variableName) {
		return idToExpression.get(variableName);
	}

	/**
	 * Returns the expression tree associated with a variable.
	 * 
	 * @param tokens stack of tokens
	 * @return expression tree of variable if it exists
	 * @throws PicassoUserException if the variable does not exist
	 */
	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		IdentifierToken t = (IdentifierToken) tokens.pop();
		String id = t.getName();
		ExpressionTreeNode mapped = idToExpression.get(id);
		if (mapped != null) {
			return mapped;
		}
		throw new PicassoUserException(ErrorType.SEMANTIC, 
				"Undefined variable: '" + id + "'",
				"Define it first using: " + id + " = <expression>");
	}
}

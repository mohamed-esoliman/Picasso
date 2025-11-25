
package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.*;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.*;

/**
 * Analyzer for the equal operation. We will assign a variable name to ExpressionTreeNode
 * 
 * @author Kidus Tegene
 */

public class EqualAnalyzer implements SemanticAnalyzerInterface {

	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		tokens.pop(); // Remove the equality sign
		
		// the right side is the expression we assign to
		ExpressionTreeNode right = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		
		// the left side will be a variable. It will be a variable without a doubt because 
        // we filter out invalid tokens in the parser code
		IdentifierToken var = (IdentifierToken) tokens.pop();

		ExpressionTreeNode left = new Variable(var.getName());
		
		return new Equal(left, right);
	}
}
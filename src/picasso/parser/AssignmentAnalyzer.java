
package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.*;
import picasso.parser.tokens.Token;
import picasso.view.ButtonPanel;
import picasso.parser.tokens.*;

/**
 * Analyzer for the equal operation. We will assign a variable name to ExpressionTreeNode
 * 
 * @author Kidus Tegene
 */

public class AssignmentAnalyzer implements SemanticAnalyzerInterface {

	
	/**
	 * Specifies expression tree generation for assignment operator
	 * It is used to assign values like var=x+y
	 * 
	 * @param tokens
	 * @return node representing the evaluated expression
	 */
	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		tokens.pop(); // Remove the equality sign
		
		// The right side is the expression we assign to
		ExpressionTreeNode right = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		
		// The left side will be a variable 
		// However, we need to make some checks if the variable is valid
		
		// Can not be empty
		if (tokens.size() == 0) {
			
			// Realized that we can enter this case if either the left or right hand side is empty
			// For now I could not figure out how to determine whether the left or the right is empty
			throw new PicassoUserException("Both left hand side and right hand side of assignment cannot be empty");
		}
		
		// Can not have more than one token
		if (tokens.size() > 1) {
			throw new PicassoUserException("Left hand side of assignment can not have more than one token");
		}
		
		// Ensure the token we have is an Identifier token 
		if (!(tokens.peek() instanceof IdentifierToken)) {
			throw new PicassoUserException("Left hand side is not a valid variable");
		}

		IdentifierToken variableName = (IdentifierToken) tokens.peek();

		// Ensure the token we have is not x or y since they are reserved
		if(variableName.getName().equals("x") || variableName.getName().equals("y")){
			throw new PicassoUserException("Can not reassign value of variable " 
									+ variableName.getName());
		}

		IdentifierToken var = (IdentifierToken) tokens.pop();
		ExpressionTreeNode left = new Variable(var.getName());
		

		// Update button panel to notify user of successful variable assignment 
		ButtonPanel buttonPanel = picasso.view.Frame.getButtonPanel();
		if (buttonPanel != null) { // added this to avoid parsing errors for when we run driver test for parser 
			buttonPanel.displayStatus("Successfully assigned variable: " + var.getName());
		}

		return new Assignment(left, right);
	}
}
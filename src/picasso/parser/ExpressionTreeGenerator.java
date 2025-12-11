package picasso.parser;

import java.util.List;
import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.tokens.*;
import picasso.parser.tokens.chars.*;
import picasso.parser.tokens.functions.*;
import picasso.parser.tokens.operations.*;

/**
 * Parses a string into an expression tree based on rules for arithmetic.
 * Uses the shunting-yard algorithm to convert infix to postfix notation.
 * 
 * @author Mohamed Soliman
 */
public class ExpressionTreeGenerator {

	/**
	 * Hook method for subclasses to receive parsing steps.
	 * Used by LearningExpressionTreeGenerator to display conversion steps.
	 * 
	 * @param message the step message
	 */
	protected void onStep(String message) {
		// Default implementation does nothing
	}

	/**
	 * Removes verbose token descriptions from a stack's string representation.
	 * 
	 * @param tokens the stack of tokens
	 * @return a simplified string representation
	 */
	private String formatTokenStack(Stack<Token> tokens) {
		return formatTokenString(tokens.toString());
	}

	/**
	 * Removes verbose token type prefixes from a string.
	 * 
	 * @param tokenStr the string to simplify
	 * @return the simplified string
	 */
	private String formatTokenString(String tokenStr) {
		return tokenStr
				.replace("Variable Token: ", "")
				.replace("Number Token: ", "")
				.replace("Character: ", "")
				.replace("Color Token: ", "")
				.replace("Image Token: ", "")
				.replace("[", "")
				.replace("]", "")
				.replace("\n", ", ")
				.replace("\r", "");
	}

	/**
	 * Converts the given string into expression tree for easier manipulation.
	 * 
	 * @param infix - a non-empty expression to parse.
	 * 
	 * @return ExpressionTreeNode representing the root node of the given infix
	 *         formula.
	 */
	public ExpressionTreeNode makeExpression(String infix) {
		Stack<Token> postfix = infixToPostfix(infix);

		if (postfix.isEmpty()) {
			return null;
		}

		SemanticAnalyzer semAnalyzer = SemanticAnalyzer.getInstance();

		ExpressionTreeNode root = semAnalyzer.generateExpressionTree(postfix);

		if (!postfix.isEmpty()) {
			throw new PicassoUserException(ErrorType.SYNTAX, 
					"Extra operands without operators or functions",
					"Check that each operator has the correct number of operands");
		}
		return root;
	}

	/**
	 * This method converts the String infix expression to a Stack of tokens, which
	 * are in postfix.
	 * 
	 * @param infix the String to parse, as we would typically write it
	 * @return a stack of tokens, in postfix order
	 */
	public Stack<Token> infixToPostfix(String infix) {

		Tokenizer tokenizer = new Tokenizer();
		List<Token> tokens = tokenizer.parseTokens(infix);

		return infixToPostfix(tokens);	
	}

	/**
	 * Converts a list of tokens in infix order to a stack of tokens in postfix order.
	 * Uses the shunting-yard algorithm.
	 * 
	 * @param tokens the tokens in infix order
	 * @return a stack of tokens in postfix order
	 */
	private Stack<Token> infixToPostfix(List<Token> tokens) {
		Stack<Token> operators = new Stack<>();
		Stack<Token> postfixResult = new Stack<>();

		for (Token token : tokens) {
			String tokenStr = formatTokenString(token.toString());

			if (token instanceof NumberToken || token instanceof ColorToken
					|| token instanceof IdentifierToken || token instanceof ImageToken) {
				postfixResult.push(token);
			} else if (token instanceof FunctionToken) {
				operators.push(token);
			} else if (token instanceof OperationInterface) {
				OperationInterface tokenOperation = (OperationInterface) token;

				// Pop operators with higher or equal precedence
				while (!operators.isEmpty() && !(operators.peek() instanceof LeftParenToken)
						&& tokenOperation.orderOfOperation() <= ((OperationInterface) operators.peek()).orderOfOperation()) {
					postfixResult.push(operators.pop());
				}
				operators.push(token);

			} else if (token instanceof CommaToken) {
				// Pop operators until we hit a left parenthesis
				while (!operators.isEmpty() && !(operators.peek() instanceof LeftParenToken)) {
					postfixResult.push(operators.pop());
				}

				if (operators.isEmpty() || !(operators.peek() instanceof LeftParenToken)) {
					throw new PicassoUserException(ErrorType.SYNTAX, 
							"Misplaced comma",
							"Commas should only appear between function arguments");
				}

			} else if (token instanceof LeftParenToken) {
				operators.push(token);
			} else if (token instanceof RightParenToken) {
				// Pop operators until we hit a left parenthesis
				while (!operators.isEmpty() && !(operators.peek() instanceof LeftParenToken)) {
					postfixResult.push(operators.pop());
				}

				if (operators.isEmpty()) {
					throw new PicassoUserException(ErrorType.SYNTAX, 
							"Missing opening parenthesis '('",
							"Each ')' must have a matching '('");
				}
				operators.pop();

				// If there's a function on top, pop it to output
				if (!operators.isEmpty() && operators.peek() instanceof FunctionToken) {
					postfixResult.push(operators.pop());
				}

			} else {
				throw new PicassoUserException(ErrorType.SYNTAX, 
						"Unrecognized token: " + token,
						"Check for typos or unsupported characters");
			}

			onStep(tokenStr + "|" + formatTokenStack(operators) + "|" + formatTokenStack(postfixResult));
		}

		// Pop remaining operators
		while (!operators.isEmpty()) {
			Token top = operators.peek();
			if (top.equals(CharTokenFactory.getToken('(')) || top.equals(CharTokenFactory.getToken(')'))) {
				throw new PicassoUserException(ErrorType.SYNTAX, 
						"Missing closing parenthesis ')'",
						"Each '(' must have a matching ')'");
			}
			postfixResult.push(operators.pop());
		}

		onStep("Final postfix: " + formatTokenStack(postfixResult));
		return postfixResult;
	}
}

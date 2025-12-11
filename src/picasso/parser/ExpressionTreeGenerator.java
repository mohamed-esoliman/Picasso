package picasso.parser;

import java.util.Iterator;
import java.util.List;
import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.tokens.*;
import picasso.parser.tokens.chars.*;
import picasso.parser.tokens.functions.*;
import picasso.parser.tokens.operations.*;

/**
 * Parses a string into an expression tree based on rules for arithmetic.
 * 
 * @author former student solution
 * @author Robert C. Duvall (added comments, exceptions)
 * @author Sara Sprenkle modified for Picasso
 * @author Kidus Tegene
 */
public class ExpressionTreeGenerator {

	
	/**
	 * Used by LearningExpressionTreeGenerator to parse a step
	 * @param message string of the message about the step
	 */
	protected void onStep(String message) {

	} 
	
	/**
	 * Removes the verbose string names we get from the string method of 
	 * @param tokens the current stack of tokens
	 * @return string of the stack of tokens without the verbose string naming
	 */
	private String removetoken(Stack<Token> tokens) {
	    return removetoken(tokens.toString());
	}
	
	/**
	 * Helper method that takes in a string and removes all the token string names and 
	 * just keeps the symbols 
	 * 
	 * @param tokenStr the string that we want to filter out
	 * @return string of the filtered token string
	 */
	private String removetoken(String tokenStr) {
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
			throw new PicassoUserException("Extra operands without operators or functions");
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
	 * This method converts the List of tokens (in infix order) to a Stack of
	 * tokens, which are in postfix.
	 * 
	 * @param tokens the Tokens, in infix order
	 * @return a stack of tokens, in postfix order
	 */
	private Stack<Token> infixToPostfix(List<Token> tokens) {
		// Algorithm for converting infix to postfix was adapted from
		// http://en.wikipedia.org/wiki/Shunting_yard_algorithm
		// Needed to handle identifiers and colors, which aren't in the original
		// algorithm.
		// May need to modify/update further...

		Stack<Token> operators = new Stack<Token>();
		Stack<Token> postfixResult = new Stack<Token>();

		Iterator<Token> iter = tokens.iterator();

		// TO DISCUSS: Is this the best way to design this code?
		// What is the code smell? What is the alternative?

		while (iter.hasNext()) {
			Token token = iter.next();
			String tokenStr = removetoken(token.toString());
			if (token instanceof NumberToken) {
				postfixResult.push(token);
			} else if (token instanceof ColorToken) {
				postfixResult.push(token);
			} else if (token instanceof IdentifierToken) {
				postfixResult.push(token);
			} else if (token instanceof ImageToken) {
				postfixResult.push(token);
			} else if (token instanceof FunctionToken) {
				operators.push(token);
			} else if (token instanceof OperationInterface) {

				/*
				 * while there is an operator, o2, at the top of the stack (this excludes left
				 * parenthesis), and either
				 * 
				 * o1 is left-associative and its precedence is less than (lower precedence) or
				 * equal to that of o2, or o1 is right-associative and its precedence is less
				 * than (lower precedence) that of o2 (SS: second case is not reflected in below
				 * code),
				 * 
				 * pop o2 off the stack, onto the output queue;
				 */
				OperationInterface tokenOperation = (OperationInterface) token;
				
				while (!operators.isEmpty() && !(operators.peek() instanceof LeftParenToken)
						&& tokenOperation.orderOfOperation() <= ((OperationInterface) operators.peek()).orderOfOperation()) {
					postfixResult.push(operators.pop());
				}

				operators.push(token);

			} else if (token instanceof CommaToken) {
				// Until the token at the top of the stack is a left
				// parenthesis, pop operators off the stack onto the output
				// queue.

				while (!operators.isEmpty() && !(operators.peek() instanceof LeftParenToken)) {
					postfixResult.push(operators.pop());
				}

				// If no left parentheses are encountered, either the
				// separator was misplaced or parentheses were mismatched.
				if (operators.isEmpty() || !(operators.peek() instanceof LeftParenToken)) {
					throw new PicassoUserException("Parentheses were mismatched.");
				}

			} else if (token instanceof LeftParenToken) {
				operators.push(token);
			} else if (token instanceof RightParenToken) {
				// Until the token at the top of the stack is a left
				// parenthesis, pop operators off the stack onto the output
				// queue.
				while (operators.size() > 0 && !(operators.peek() instanceof LeftParenToken)) {
					postfixResult.push(operators.pop());
				}

				// Pop the left parenthesis from the stack, but not onto the
				// output queue.
				if (operators.isEmpty()) {
					throw new PicassoUserException("Missing (");
				}
				operators.pop();

				// If the token at the top of the stack is a function token, pop
				// it onto the output queue.
				if (operators.size() > 0 && operators.peek() instanceof FunctionToken) {
					postfixResult.push(operators.pop());
				}

			} else {
				throw new PicassoUserException("ERROR: No match: " + token);	
			}
			onStep(tokenStr + "|" + removetoken(operators) + "|" + removetoken(postfixResult));
			// System.out.println("Postfix: " + postfixResult);
		}

		while (!operators.isEmpty()) {

			// If the operator token on the top of the stack is a parenthesis,
			// then there are mismatched parentheses.

			Token top = operators.peek();

			if (top.equals(CharTokenFactory.getToken('(')) || top.equals(CharTokenFactory.getToken(')'))) {
				throw new PicassoUserException("Mismatched Parentheses");
			}
			postfixResult.push(operators.pop());
		}

		// System.out.println(postfixResult);
		onStep("Final postfix: " + removetoken(postfixResult));
		return postfixResult;

	}
}

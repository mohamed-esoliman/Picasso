package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Clamp;
import picasso.parser.tokens.Token;

/**
 * Handles parsing the clamp function.
 * 
 * @author Kidus Tegene 
 * 
 */
public class ClampAnalyzer extends UnaryFunctionAnalyzer {

	
	/**
	 * Specifies how to generate a new node for Clamp 
	 * 
	 * @param paramETN the inside expression 
	 * @return a node containing this function applied to the input 
	 */
	@Override
	protected ExpressionTreeNode newNode(ExpressionTreeNode paramETN) {
		return new Clamp(paramETN);
	}

}
